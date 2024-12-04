package com.illuminarean.miraoto.view

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomAlertDialog
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.Utils.removeSpace
import com.illuminarean.miraoto.viewmodel.LoginEvents
import com.illuminarean.miraoto.viewmodel.LoginStates
import com.illuminarean.miraoto.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel(),
    onClickResetPassword: () -> Unit,
    onClickSignUp: () -> Unit,
    moveMainScreen: () -> Unit,
    appFinish: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    val email: String by loginViewModel.email.collectAsStateWithLifecycle()
    val password: String by loginViewModel.password.collectAsStateWithLifecycle()
    val loginTextState: Pair<TextFieldState, TextFieldState> by loginViewModel.loginTextFieldState.collectAsStateWithLifecycle()
    val loginStates: LoginStates by loginViewModel.loginStates.collectAsStateWithLifecycle()
    val loginEvents: LoginEvents by loginViewModel.loginEvents.collectAsStateWithLifecycle()

    when (loginEvents) {
        is LoginEvents.LoginSuccess -> {
            loginViewModel.setLoginEvents(LoginEvents.Init)
            moveMainScreen()
        }
        else -> {}
    }

    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.white)
                .safeContentPadding()
        ) {
            CustomHeader(headerTitle = null, headerIconType = HeaderIconType.CLOSE, onClick = {})
            Column(
                modifier = Modifier.padding(start = 20.dp, top = 40.dp, end = 20.dp)
            ) {
                CustomText(
                    value = R.string.login,
                    textSize = 28,
                    isBold = true
                )
                Spacer(modifier = Modifier.padding(top = 8.dp))
                CustomText(value = R.string.login_sub_title, textSize = 16)
                Spacer(modifier = Modifier.padding(top = 39.dp))
                CustomOutlinedTextField(
                    value = email,
                    placeHolder = R.string.enter_email,
                    state = if (loginTextState.first == TextFieldState.CONFIRM) TextFieldState.ACTIVE else loginTextState.first,
                    maxLength = 50,
                    keyboardType = KeyboardType.Email,
                    onChangeText = { newValue ->
                        val newEmail = newValue.removeSpace() ?: ""
                        loginViewModel.setEmailState(newEmail)
                        loginViewModel.setEmail(newEmail)
                    }
                )
                if (loginTextState.first == TextFieldState.ERROR) {
                    Spacer(modifier = Modifier.padding(top = 5.dp))
                    CustomText(value = R.string.incorrect_email_format, textSize = 12, textColor = Color.red_500)
                }
                Spacer(modifier = Modifier.padding(top = 24.dp))
                CustomOutlinedTextField(
                    value = password,
                    placeHolder = R.string.password_placeholder,
                    state = if (loginTextState.second == TextFieldState.CONFIRM) TextFieldState.ACTIVE else loginTextState.second,
                    maxLength = 20,
                    keyboardType = KeyboardType.Password,
                    onChangeText = { newValue ->
                        val newPassword = newValue.removeSpace() ?: ""
                        loginViewModel.setPasswordState(newPassword)
                        loginViewModel.setPassword(newPassword)
                    }
                )
                if (loginTextState.second == TextFieldState.ERROR) {
                    Spacer(modifier = Modifier.padding(top = 5.dp))
                    CustomText(value = R.string.password_guideline, textSize = 12, textColor = Color.red_500)
                }
                Spacer(modifier = Modifier.padding(top = 40.dp))
                CustomFilledButton(
                    onClick = {
                        focusManager.clearFocus()
                        loginViewModel.requestLogin()
                    },
                    loginTextState.first == TextFieldState.CONFIRM && loginTextState.second == TextFieldState.CONFIRM,
                    text = R.string.login,
                    14,
                    Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.padding(top = 14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    CustomText(
                        modifier = Modifier.clickable {
                                focusManager.clearFocus()
                                onClickResetPassword()
                                       },
                        value = R.string.reset_password,
                        textSize = 13,
                        textColor = Color.grey_200
                    )
                    CustomText(
                        value = "|",
                        textSize = 13,
                        textColor = Color.grey_100
                    )
                    CustomText(
                        modifier = Modifier.clickable {
                                focusManager.clearFocus()
                                onClickSignUp()
                                       },
                        value = R.string.email_sign_up,
                        textSize = 13,
                        textColor = Color.grey_200,
                    )
                }
            }
        }

        when (loginStates) {
            LoginStates.Init -> {}
            LoginStates.LoginError -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.grey_900_alpha_40)
                ) {
                    CustomAlertDialog(
                        modifier = Modifier.align(Alignment.Center),
                        value = R.string.alert_check_email_password,
                        buttonString = arrayListOf(R.string.confirm),
                        onClickButton = arrayListOf({ loginViewModel.setLoginStates(LoginStates.Init) })
                    )
                }
            }
        }
    }
    BackHandler {
        appFinish()
    }
}

@Preview
@Composable
fun PreviewLoginScreen() {
    LoginScreen(onClickResetPassword = {}, onClickSignUp = {}, moveMainScreen = {}, appFinish = {})
}