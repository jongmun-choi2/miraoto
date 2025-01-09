package com.illuminarean.miraoto.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.DeliveryTextFieldState
import com.illuminarean.miraoto.model.RecentProjectListResponse
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.repository.UserRepository
import com.illuminarean.miraoto.retrofit.NetworkException
import com.illuminarean.miraoto.utils.Utils.calculateAge
import com.illuminarean.miraoto.utils.Utils.checkPassword
import com.illuminarean.miraoto.utils.Utils.checkPhoneNumber
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    application: Application,
    private val repository: UserRepository
) : BaseViewModel(application) {

    // 유저 정보 수정 - TextField 상태에 대한 변수 (이름, 생년월일, 전화번호)
    private val _userInfoTextFieldState = MutableStateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>(value = Triple(TextFieldState.ACTIVE, TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val userInfoTextFieldState: StateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>
        get() = _userInfoTextFieldState

    // 비밀번호 변경 - TextField 상태에 대한 변수 (현재 비밀번호, 새 비밀번호, 확인 비밀번호)
    private val _passwordTextFieldState = MutableStateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>(value = Triple(TextFieldState.ACTIVE, TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val passwordTextFieldState: StateFlow<Triple<TextFieldState, TextFieldState, TextFieldState>>
        get() = _passwordTextFieldState

    // 주소 변경 - TextField 상태에 대한 변수
    private val _deliveryAddressTextFieldState = MutableStateFlow<DeliveryTextFieldState>(DeliveryTextFieldState())
    val deliveryAddressTextFieldState: StateFlow<DeliveryTextFieldState>
        get() = _deliveryAddressTextFieldState

    private val _passwordData = MutableStateFlow<ChangePasswordRequest>(ChangePasswordRequest("", "", ""))
    val passwordData: StateFlow<ChangePasswordRequest>
        get() = _passwordData

    private val _userEvents = MutableSharedFlow<UserEvents>()
    val userEvents: SharedFlow<UserEvents>
        get() = _userEvents

    private val _recentProjectList = MutableStateFlow<List<RecentProjectListResponse.RecentProjectListItem>>(value = listOf())
    val recentProjectList: StateFlow<List<RecentProjectListResponse.RecentProjectListItem>>
        get() = _recentProjectList

    fun getUserData() {
        if(MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) getUserInfo(repository)
        else _userData.value = User(isInit = true)
    }

    fun isLogin() : Boolean {
        return userData.value.id > 0
    }

    fun setPasswordData(passwordData: ChangePasswordRequest) {
        viewModelScope.launch {
            _passwordData.emit(passwordData)
        }
    }

    fun setUserEvents(userEvents: UserEvents) {
        viewModelScope.launch {
            _userEvents.emit(userEvents)
        }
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

    fun setPasswordTextFieldState() {
        viewModelScope.launch {
            _passwordTextFieldState.emit(Triple(
                when {
                    passwordData.value.currentPassword.isEmpty() -> TextFieldState.ACTIVE
                    passwordData.value.currentPassword.checkPassword() -> TextFieldState.CONFIRM
                    else -> TextFieldState.ERROR
                },
                when {
                    passwordData.value.newPassword.isEmpty() -> TextFieldState.ACTIVE
                    passwordData.value.currentPassword == passwordData.value.newPassword -> TextFieldState.ERROR
                    passwordData.value.newPassword.checkPassword() -> TextFieldState.CONFIRM
                    else -> TextFieldState.ERROR
                },
                when {
                    passwordData.value.confirmNewPassword.isEmpty() -> TextFieldState.ACTIVE
                    passwordData.value.newPassword == passwordData.value.confirmNewPassword -> TextFieldState.CONFIRM
                    else -> TextFieldState.ERROR
                }
            ))
        }
    }

    fun setDeliveryAddressTextFieldState() {
        val deliveryAddress = userData.value.delivery
        _deliveryAddressTextFieldState.value = DeliveryTextFieldState(
            receiverName = if (deliveryAddress.receiverName.isNullOrEmpty()) TextFieldState.ACTIVE else TextFieldState.CONFIRM,
            receiverPhone = when {
                deliveryAddress.receiverPhone.isNullOrEmpty() -> TextFieldState.ACTIVE
                deliveryAddress.receiverPhone.checkPhoneNumber() -> TextFieldState.CONFIRM
                else -> TextFieldState.ERROR
            },
            postalCode = when {
                deliveryAddress.postalCode.isNullOrEmpty() -> TextFieldState.ACTIVE
                deliveryAddress.postalCode.length == 7 -> TextFieldState.CONFIRM
                else -> TextFieldState.ERROR
            },
            province = if (deliveryAddress.province.isNullOrEmpty()) TextFieldState.ACTIVE else TextFieldState.CONFIRM,
            city = if (deliveryAddress.city.isNullOrEmpty()) TextFieldState.ACTIVE else TextFieldState.CONFIRM,
            address1 = if (deliveryAddress.address1.isNullOrEmpty()) TextFieldState.ACTIVE else TextFieldState.CONFIRM,
            address2 = if (deliveryAddress.address2.isNullOrEmpty()) TextFieldState.ACTIVE else TextFieldState.CONFIRM
        )
    }

    fun editUserData() {
        val request = UpdateUserDataRequest(name = userData.value.name, gender = userData.value.gender, dateOfBirth = userData.value.dateOfBirth, phone = userData.value.phone, delivery = userData.value.delivery)
        viewModelScope.launch {
            try {
                prevUnit = { editUserData() }
                repository.updateUserData(request).onSuccess {
                    getUserData()
                    _userEvents.emit(UserEvents.SuccessEditUserData)
                }.onFailure {
                    when(it) {
                        is NetworkException -> {
                            when (it.code) {
                                "11001" -> {
                                    refreshToken(repository, prevUnit)
                                }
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

    fun getRecentProjectList() {
        viewModelScope.launch {
            try {
                prevUnit = { getRecentProjectList() }
                repository.getRecentProjectList().onSuccess { response ->
                    _recentProjectList.emit(response.items)
                }.onFailure {
                    when(it) {
                        is NetworkException -> {
                            when (it.code) {
                                "11001" -> {
                                    refreshToken(repository, prevUnit)
                                }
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
                getUserData()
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