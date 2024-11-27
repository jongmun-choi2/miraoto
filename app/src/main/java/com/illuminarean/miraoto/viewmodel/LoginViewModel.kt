package com.illuminarean.miraoto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.repository.LoginRepository
import com.illuminarean.miraoto.utils.Utils.checkEmail
import com.illuminarean.miraoto.utils.Utils.checkPassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: LoginRepository
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    // email, password 한쌍으로 묶어서 사용
    private val _loginTextFieldState = MutableStateFlow<Pair<TextFieldState, TextFieldState>>(Pair(TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val loginTextFieldState: StateFlow<Pair<TextFieldState, TextFieldState>> = _loginTextFieldState.asStateFlow()

    private val _loginStates = MutableStateFlow<LoginStates>(LoginStates.Init)
    val loginStates: StateFlow<LoginStates> = _loginStates.asStateFlow()

    private val _loginEvents = MutableStateFlow<LoginEvents>(LoginEvents.Init)
    val loginEvents: StateFlow<LoginEvents> = _loginEvents.asStateFlow()

    fun setEmail(email: String) {
        _email.value = email
    }

    fun setPassword(password: String) {
        _password.value = password
    }

    private fun setLoginTextFieldState(textFieldState: Pair<TextFieldState, TextFieldState>) {
        _loginTextFieldState.value = textFieldState
    }

    fun setLoginStates(loginStates: LoginStates) {
        viewModelScope.launch {
            _loginStates.value = loginStates
        }
    }

    fun setLoginEvents(loginEvents: LoginEvents) {
        viewModelScope.launch {
            _loginEvents.value = loginEvents
        }
    }

    fun requestLogin() {
        viewModelScope.launch {
            val response = repository.login(LoginRequest(email.value, password.value))
            try {
                if (response.isSuccessful) {
                    setLoginEvents(LoginEvents.LoginSuccess)
                } else {
                    when (response.code()) {
                        404 -> {
                            setLoginStates(LoginStates.LoginError)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setLoginEvents(LoginEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setLoginEvents(LoginEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun checkSignUpEmail() {
        viewModelScope.launch {
            val response = repository.checkSignUpEmail(email.value)
            try {
                if (response.isSuccessful) {
                    setLoginEvents(LoginEvents.ConfirmEmail)
                } else {
                    when (response.code()) {
                        404 -> {
                            setLoginStates(LoginStates.LoginError)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setLoginEvents(LoginEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setLoginEvents(LoginEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun setEmailTextFieldState(email: String?) {
        val emailState = when {
            email.isNullOrEmpty() -> TextFieldState.ACTIVE
            email.checkEmail() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR

        }
        setLoginTextFieldState(Pair(emailState, loginTextFieldState.value.second))
    }

    fun setPasswordTextFieldState(password: String?) {
        val passwordState = when {
            password.isNullOrEmpty() -> TextFieldState.ACTIVE
            password.checkPassword() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR
        }
        setLoginTextFieldState(Pair(loginTextFieldState.value.first, passwordState))
    }
}

sealed class LoginStates {
    data object Init : LoginStates()
    data object LoginError : LoginStates()
}

sealed class LoginEvents {
    data object Init : LoginEvents()
    data object ConfirmEmail : LoginEvents()
    data object LoginSuccess : LoginEvents()
    data class Error(val errorCode: Int, val errorMessage: String) : LoginEvents()
}