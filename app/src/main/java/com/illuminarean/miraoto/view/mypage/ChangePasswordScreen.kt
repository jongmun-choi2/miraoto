package com.illuminarean.miraoto.view.mypage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.addFocusCleaner
import com.illuminarean.miraoto.viewmodel.UserEvents

@Composable
fun ChangePasswordScreen(
    passwordData: ChangePasswordRequest,
    passwordTextFieldState: Triple<TextFieldState, TextFieldState, TextFieldState>,
    changePasswordData: (ChangePasswordRequest) -> Unit,
    passwordEvents: UserEvents,
    onClickClose: () -> Unit,
    setPassword: () -> Unit
    ) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier = Modifier.fillMaxSize().imePadding()
    ) {
        Column(
            modifier = Modifier
                .background(Color.white)
                .safeContentPadding()
                .addFocusCleaner(focusManager)
        ) {
            CustomHeader(
                headerTitle = R.string.change_password,
                headerIconType = HeaderIconType.ARROW,
                onClick = onClickClose,
                focusManager = focusManager
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = passwordData.currentPassword,
                        headerTitle = R.string.current_password,
                        placeHolder = R.string.current_password_content,
                        state = passwordTextFieldState.first,
                        errorMessage = if (passwordEvents == UserEvents.ErrorWrongPassword) R.string.wrong_password else R.string.password_guideline,
                        maxLength = 20,
                        keyboardType = KeyboardType.Password,
                        onChangeText = { newValue ->
                            changePasswordData(ChangePasswordRequest(currentPassword = newValue, newPassword = passwordData.newPassword, confirmNewPassword = passwordData.confirmNewPassword))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = passwordData.newPassword,
                        headerTitle = R.string.new_password,
                        placeHolder = R.string.setting_new_password_content,
                        state = passwordTextFieldState.second,
                        errorMessage = if (passwordData.currentPassword == passwordData.newPassword) R.string.can_not_same_password else R.string.password_guideline,
                        maxLength = 20,
                        keyboardType = KeyboardType.Password,
                        onChangeText = { newValue ->
                            changePasswordData(ChangePasswordRequest(currentPassword = passwordData.currentPassword, newPassword = newValue, confirmNewPassword = passwordData.confirmNewPassword))
                        }
                    )
                    if (passwordTextFieldState.second != TextFieldState.ERROR) {
                        Spacer(modifier = Modifier.padding(top = 4.dp))
                        CustomText(value = stringResource(id = R.string.password_guideline), textSize = 12,
                            textColor = Color.grey_100)
                    }
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = passwordData.confirmNewPassword,
                        placeHolder = R.string.reenter_password,
                        state = passwordTextFieldState.third,
                        errorMessage = R.string.not_match_password,
                        maxLength = 20,
                        keyboardType = KeyboardType.Password,
                        onChangeText = { newValue ->
                            changePasswordData(ChangePasswordRequest(currentPassword = passwordData.currentPassword, newPassword = passwordData.newPassword, confirmNewPassword = newValue))
                        }
                    )
                }
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 38.dp),
                    onClick = setPassword,
                    enabled = passwordTextFieldState.first == TextFieldState.CONFIRM && passwordTextFieldState.second == TextFieldState.CONFIRM && passwordTextFieldState.third == TextFieldState.CONFIRM,
                    text = R.string.complete,
                    textSize = 14,
                    focusManager = focusManager
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewChangePasswordScreen() {
    EditPersonalInfoScreen(userInfo = User(),
        userInfoTextFieldState = Triple(TextFieldState.ACTIVE, TextFieldState.ACTIVE, TextFieldState.ACTIVE),
        onClickClose = {},
        setUserData = {},
        onClickEditUserInfo = {}
    )
}