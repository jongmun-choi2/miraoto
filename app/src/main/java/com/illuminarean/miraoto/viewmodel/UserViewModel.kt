package com.illuminarean.miraoto.viewmodel

import android.app.Application
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.model.User
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.repository.UserRepository
import com.illuminarean.miraoto.utils.Utils.calculateAge
import com.illuminarean.miraoto.utils.Utils.checkPhoneNumber
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    application: Application,
    private val repository: UserRepository
) : BaseViewModel(application) {

    // TextField 상태에 대한 변수 (이름, 생년월일, 전화번호)
    private val _userInfoTextFieldState = MutableStateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>(value = Triple(TextFieldState.ACTIVE, TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val userInfoTextFieldState: StateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>
        get() = _userInfoTextFieldState

    private val _userEvents = MutableSharedFlow<UserEvents>()
    val userEvents: SharedFlow<UserEvents>
        get() = _userEvents

    fun getUserData() {
        if(MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) getUserInfo(repository)
        else _userData.value = User(isInit = true)
    }

    fun isLogin() : Boolean {
        return userData.value.id!= -1
    }

    fun setUserInfoTextFieldState() {
        _userInfoTextFieldState.value = Triple(
            if (userData.value.name.length < 2) TextFieldState.ERROR else TextFieldState.CONFIRM,
            when {
                userData.value.dateOfBirth == null -> TextFieldState.ACTIVE
                calculateAge(userData.value.dateOfBirth!!.replace("-","").toLong()) < 14 -> TextFieldState.ERROR
                else -> TextFieldState.CONFIRM
            },
            when {
                userData.value.phone.isNullOrEmpty() -> TextFieldState.ACTIVE
                userData.value.phone.checkPhoneNumber() -> TextFieldState.CONFIRM
                else -> TextFieldState.ERROR
            }
        )
    }

    fun editUserData() {
        val request = UpdateUserDataRequest(name = userData.value.name, gender = userData.value.gender, dateOfBirth = userData.value.dateOfBirth, phone = userData.value.phone, delivery = userData.value.delivery)
        viewModelScope.launch {
            try {
                prevUnit = { editUserData() }
                repository.updateUserData(request).let { response ->
                    if (response.isSuccessful) {
                        _userEvents.emit(UserEvents.SuccessEditUserData)
                    } else {
                        when (response.code()) {
                            401 -> {
                                refreshToken(repository, prevUnit)
                            }
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                _networkDisconnect.emit(true)
            } catch (e: SocketTimeoutException) {
                _networkDisconnect.emit(true)
            }
        }
    }

    fun changePassword() {
        viewModelScope.launch {
            val response = repository.changePassword(passwordData.value)
            prevUnit = { changePassword() }
            response.onSuccess {
                setUserEvents(UserEvents.SuccessEditUserData)
            }.onFailure {
                when (it) {
                    is NetworkException -> {
                        when(it.code) {
                            "11001" -> {
                                refreshToken(repository, prevUnit)
                            }
                            "12005" -> {
                                _passwordTextFieldState.emit(Triple(TextFieldState.ERROR, passwordTextFieldState.value.second, passwordTextFieldState.value.third))
                                setUserEvents(UserEvents.ErrorWrongPassword)
                            }
                            else -> {
                                setUserEvents(UserEvents.Error(errorMessage = it.message ?: ""))
                            }
                        }
                    }
                    else -> {
                        setUserEvents(UserEvents.Error(errorMessage = it.message ?: ""))
                    }
                }
            }
        }
    }
}

sealed class UserEvents {
    data object Init : UserEvents()
    data object SuccessEditUserData : UserEvents()
    data object ErrorWrongPassword : UserEvents()
    data class Error(val errorCode: Int? = null, val errorMessage: String) : UserEvents()
}