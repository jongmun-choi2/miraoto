package com.illuminarean.miraoto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.repository.LoginRepository
import com.illuminarean.miraoto.utils.Utils.checkPassword
import com.illuminarean.miraoto.utils.Utils.setEmailTextFieldState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    private val repository: LoginRepository
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _emailState = MutableStateFlow(TextFieldState.ACTIVE)
    val emailState: StateFlow<TextFieldState> = _emailState.asStateFlow()

    private val _password = MutableStateFlow<Pair<String, String>>(Pair("", ""))
    val password: StateFlow<Pair<String, String>> = _password.asStateFlow()

    private val _passwordState = MutableStateFlow<Pair<TextFieldState, TextFieldState>>(Pair(TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val passwordState: StateFlow<Pair<TextFieldState, TextFieldState>> = _passwordState.asStateFlow()

    private val _resetPasswordEvents = MutableSharedFlow<ResetPasswordEvents>()
    val resetPasswordEvents: SharedFlow<ResetPasswordEvents> = _resetPasswordEvents.asSharedFlow()

    fun setEmail(email: String) {
        _email.value = email
    }

    fun setEmailState(email: String) {
        _emailState.value = setEmailTextFieldState(email)
    }

    fun setPassword(newPassword: Pair<String?, String?>) {
        _password.value = Pair(
            if (newPassword.first == null) password.value.first else newPassword.first.toString(),
            if (newPassword.second == null) password.value.second else newPassword.second.toString()
        )
        setPasswordState()
    }

    fun setPasswordState() {
        _passwordState.value = Pair(
            when {
                password.value.first.isEmpty() -> TextFieldState.ACTIVE
                password.value.first.checkPassword() -> TextFieldState.CONFIRM
                !password.value.first.checkPassword() -> TextFieldState.ERROR
                else -> TextFieldState.ACTIVE
            },
            when {
                password.value.second.isEmpty() -> TextFieldState.ACTIVE
                password.value.first == password.value.second -> TextFieldState.CONFIRM
                else -> TextFieldState.ERROR
            }
        )
    }

    fun setResetPasswordEvents(events: ResetPasswordEvents) {
        viewModelScope.launch {
            _resetPasswordEvents.emit(events)
        }
    }

    fun sendEmailToSignUp(success: () -> Unit) {
        viewModelScope.launch {
            val response = repository.sendEmailToSignUp(email.value)
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        401 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotRegisterEmail)
                        }
                        409 -> {
                            setResetPasswordEvents(ResetPasswordEvents.DuplicatedEmail)
                        }
                        429 -> {
                            setResetPasswordEvents(ResetPasswordEvents.ExceededEmailVerification)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun checkResetEmail(success: () -> Unit) {
        viewModelScope.launch {
            val response = repository.checkResetEmail(email.value)
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        401 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotRegisterEmail)
                        }
                        429 -> {
                            setResetPasswordEvents(ResetPasswordEvents.ExceededEmailVerification)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun confirmEmailToSignUp(success: () -> Unit) {
        viewModelScope.launch {
            val response = repository.confirmEmailToSignUp(email.value)
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        403 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotConfirmEmail)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun confirmResetEmail(success: () -> Unit) {
        viewModelScope.launch {
            val response = repository.confirmResetEmail(email.value)
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        403 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotConfirmEmail)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun signUp(success: () -> Unit) {
        viewModelScope.launch {
            val response = repository.signUp(SignUpRequest(name.value, email.value, password.value.first, password.value.second, dateOfBirth.value, policeConsents.value.third))
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        401 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotRegisterEmail)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun setNewPassword(success : () -> Unit) {
        viewModelScope.launch {
            val response = repository.setNewPassword(SetNewPasswordRequest(email = email.value, password = password.value.first, confirm_password = password.value.second))
            try {
                if (response.isSuccessful) {
                    success()
                } else {
                    when (response.code()) {
                        401 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotConfirmEmail)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }

    fun resetEmailVerification() {
        viewModelScope.launch {
            val response = repository.resetEmailVerification(ResetEmailVerificationRequest(email = email.value, type = "PASSWORD_RESET"))
            try {
                if (response.isSuccessful) {
                    setResetPasswordEvents(ResetPasswordEvents.SuccessResetEmailVerification)
                } else {
                    when (response.code()) {
                        401 -> {
                            setResetPasswordEvents(ResetPasswordEvents.NotConfirmEmail)
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            } catch (e: SocketTimeoutException) {
                setResetPasswordEvents(ResetPasswordEvents.Error(response.code(), response.errorBody().toString()))
            }
        }
    }
}

sealed class ResetPasswordEvents {
    data object Init : ResetPasswordEvents()
    data object NotRegisterEmail : ResetPasswordEvents()
    data object SendEmail : ResetPasswordEvents()
    data object SuccessResetEmailVerification : ResetPasswordEvents()
    data object ConfirmEmail : ResetPasswordEvents()
    data object SuccessResetPassword : ResetPasswordEvents()
    data class Error(val errorCode: Int, val errorMessage: String) : ResetPasswordEvents()

    // Alert
    data object ResendEmail : ResetPasswordEvents()
    data object NotConfirmEmail : ResetPasswordEvents()
    data object DuplicatedEmail : ResetPasswordEvents()
    data object ExceededEmailVerification : ResetPasswordEvents()
    data object ClickClose : ResetPasswordEvents()
    data object ResetEmailVerification : ResetPasswordEvents()
    data object MoveToLogin : ResetPasswordEvents()
}