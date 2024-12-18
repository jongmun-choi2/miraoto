package com.illuminarean.miraoto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.repository.LoginRepository
import com.illuminarean.miraoto.utils.Utils.calculateAge
import com.illuminarean.miraoto.utils.Utils.checkPassword
import com.illuminarean.miraoto.utils.Utils.setEmailTextFieldState
import com.illuminarean.miraoto.view.PoliceConsent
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

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _dateOfBirth = MutableStateFlow("")
    val dateOfBirth: StateFlow<String> = _dateOfBirth.asStateFlow()

    // 사용자 정보 - 이름, 생년월일
    private val _userInfoState = MutableStateFlow(Pair(TextFieldState.ACTIVE, TextFieldState.ACTIVE))
    val userInfoState: StateFlow<Pair<TextFieldState, TextFieldState>> = _userInfoState.asStateFlow()

    // 이용 약관 전체 동의
    private val _fullAgreement = MutableStateFlow(false)
    val fullAgreement: StateFlow<Boolean> = _fullAgreement.asStateFlow()

    // 약관 동의 변수 (서비스 이용 약관, 개인정보 처리 방침, 마케팅 정보 수신)
    private val _policeConsents = MutableStateFlow(Triple(false, false, false))
    val policeConsents: StateFlow<Triple<Boolean, Boolean, Boolean>> = _policeConsents.asStateFlow()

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

    fun setName(name: String) {
        _name.value = name
        setNameState(name)
    }

    fun setNameState(name: String) {
        val nameState = when(name.length) {
            0 -> TextFieldState.ACTIVE
            1 -> TextFieldState.ERROR
            else -> TextFieldState.CONFIRM
        }
        _userInfoState.value = Pair(nameState, userInfoState.value.second)
    }

    fun setDateOfBirth(dateOfBirth: String?) {
        if (dateOfBirth.isNullOrEmpty()) {
            _userInfoState.value = Pair(userInfoState.value.first, TextFieldState.ACTIVE)
        } else {
            val date = "${dateOfBirth.substring(0,4)}-${dateOfBirth.substring(4,6)}-${dateOfBirth.substring(6)}"
            _dateOfBirth.value = date
            setDateOfBirthState(dateOfBirth.toLong())
        }
    }

    fun setDateOfBirthState(dateOfBirth: Long) {
        val dateOfBirthState = if (calculateAge(dateOfBirth) < 14) TextFieldState.ERROR else TextFieldState.CONFIRM
        _userInfoState.value = Pair(userInfoState.value.first, dateOfBirthState)
    }

    fun setFullAgreement() {
        _fullAgreement.value = !fullAgreement.value
        _policeConsents.value = Triple(fullAgreement.value, fullAgreement.value, fullAgreement.value)
    }

    // checkBox를 통해 약관을 동의할 경우
    fun setPoliceConsent(policeConsent: PoliceConsent) {
        _policeConsents.value = Triple(
            if (policeConsent == PoliceConsent.SERVICE) !_policeConsents.value.first else _policeConsents.value.first,
            if (policeConsent == PoliceConsent.PRIVACY) !_policeConsents.value.second else _policeConsents.value.second,
            if (policeConsent == PoliceConsent.MARKETING) !_policeConsents.value.third else _policeConsents.value.third)
        _fullAgreement.value = _policeConsents.value.first && _policeConsents.value.second && _policeConsents.value.third
    }

    // 약관 상세인 BottomSheet에서 버튼을 통해 약관을 동의할 경우
    fun agreePoliceConsent(policeConsent: PoliceConsent) {
        _policeConsents.value = Triple(
            if (policeConsent == PoliceConsent.SERVICE) true else _policeConsents.value.first,
            if (policeConsent == PoliceConsent.PRIVACY) true else _policeConsents.value.second,
            if (policeConsent == PoliceConsent.MARKETING) true else _policeConsents.value.third)
        _fullAgreement.value = _policeConsents.value.first && _policeConsents.value.second && _policeConsents.value.third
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