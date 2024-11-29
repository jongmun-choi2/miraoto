package com.illuminarean.miraoto.utils

import android.util.Patterns
import com.illuminarean.miraoto.customCompose.TextFieldState
import java.util.regex.Pattern

object Utils {

    fun String?.checkEmail(): Boolean {
        return this?.let { Patterns.EMAIL_ADDRESS.matcher(it).matches() } ?: false
    }

    fun String?.checkPassword(): Boolean {
        // 비밀번호 정규식 - 영문, 숫자, 특수 문자 각 1개 이상 포함 / 8~20자 사이
        val passwordPattern = Pattern.compile("^(?=.*[a-zA-Z])(?=.*[!@#\$%^*+=-])(?=.*[0-9]).{8,20}\$")
        return this?.let { passwordPattern.matcher(it).matches() } ?: false
    }

    fun String?.removeSpace(): String? {
        return this?.replace(" ", "")
    }

    fun setEmailTextFieldState(email: String?): TextFieldState {
        return when {
            email.isNullOrEmpty() -> TextFieldState.ACTIVE
            email.checkEmail() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR
        }
    }

    fun setPasswordTextFieldState(password: String?): TextFieldState {
        return when {
            password.isNullOrEmpty() -> TextFieldState.ACTIVE
            password.checkPassword() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR
        }
    }
}