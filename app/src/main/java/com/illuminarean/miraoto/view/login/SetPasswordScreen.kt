package com.illuminarean.miraoto.view.login

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomAlertDialog
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.addFocusCleaner
import com.illuminarean.miraoto.utils.Utils.removeSpace
import com.illuminarean.miraoto.viewmodel.ResetPasswordEvents

@Composable
fun SetPasswordScreen(
    isSignUp: Boolean,
    password: Pair<String, String>,
    passwordStates: Pair<TextFieldState, TextFieldState>,
    setPassword: (Pair<String?, String?>) -> Unit,
    events:ResetPasswordEvents,
    onClickBackButton: () -> Unit,
    onClickClose: () -> Unit,
    onClickSetPassword: () -> Unit,
    onClickAlert: (ResetPasswordEvents) -> Unit
) {

    val focusManager = LocalFocusManager.current

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .background(Color.white)
                .safeContentPadding()
                .addFocusCleaner(focusManager)
        ) {
            CustomHeader(
                headerTitle = if (isSignUp) R.string.setting_password else R.string.setting_new_password,
                headerIconType = HeaderIconType.CLOSE,
                onClick = onClickBackButton,
                focusManager = focusManager
            )
            Column(
                modifier = Modifier
                    .padding(start = 20.dp, top = 24.dp, end = 20.dp, bottom = 40.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    CustomText(value = if (isSignUp)R.string.setting_password_content else R.string.setting_new_password_content, textSize = 16)
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = password.first,
                        placeHolder = if (isSignUp)R.string.setting_password_content else R.string.setting_new_password_content,
                        state = passwordStates.first,
                        keyboardType = KeyboardType.Password,
                        errorMessage = R.string.password_guideline,
                        maxLength = 20,
                        onChangeText = { newValue ->
                            val newPassword = newValue.removeSpace() ?: ""
                            setPassword(Pair(newPassword, null))
                        }
                    )
                    if (passwordStates.first != TextFieldState.ERROR) {
                        Spacer(modifier = Modifier.padding(top = 4.dp))
                        CustomText(value = stringResource(id = R.string.password_guideline), textSize = 12,
                            textColor = Color.grey_100)
                    }
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = password.second,
                        placeHolder = R.string.reenter_password,
                        state = passwordStates.second,
                        keyboardType = KeyboardType.Password,
                        errorMessage = R.string.not_match_password,
                        maxLength = 20,
                        onChangeText = { newValue ->
                            val newPassword = newValue.removeSpace() ?: ""
                            setPassword(Pair(null, newPassword))
                        }
                    )
                }
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onClickSetPassword,
                    enabled = passwordStates.first == TextFieldState.CONFIRM && passwordStates.second == TextFieldState.CONFIRM,
                    text = if (isSignUp) R.string.next else R.string.complete,
                    textSize = 14,
                    focusManager = focusManager
                )
            }
        }
        if (events == ResetPasswordEvents.ClickClose) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.grey_900_alpha_40)
                    .clickable(enabled = false) {}
            ) {
                CustomAlertDialog(
                    modifier = Modifier.align(Alignment.Center),
                    value = if (isSignUp) R.string.click_close_signup else R.string.click_close_reset_password,
                    buttonString = arrayListOf(
                        R.string.cancel, R.string.confirm
                    ),
                    onClickButton = arrayListOf(
                        { onClickAlert(ResetPasswordEvents.Init) }, { onClickClose() }
                    )
                )
            }
        }
    }

    BackHandler {
        onClickBackButton()
    }
}

@Preview
@Composable
fun PreviewSetNewPasswordScreen() {
    SetPasswordScreen(true, Pair("",""), Pair(TextFieldState.ACTIVE, TextFieldState.ACTIVE), {}, ResetPasswordEvents.Init, {}, {}, {}, {})
}