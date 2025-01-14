package com.illuminarean.miraoto.view.login

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
fun SendEmailScreen(
    isSignUp: Boolean,
    email: String,
    emailState: TextFieldState,
    resetPasswordEvents: ResetPasswordEvents,
    setEmail: (String) -> Unit,
    onClickBackButton: () -> Unit,
    onClickSendEmailButton: () -> Unit,
    onClickAlert: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.white)
                .safeContentPadding()
                .addFocusCleaner(focusManager)
        ) {
            CustomHeader(
                headerTitle = if (isSignUp) R.string.email_sign_up else R.string.reset_password,
                headerIconType = HeaderIconType.ARROW,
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
                    CustomText(
                        value = if (isSignUp) R.string.signup_email_content else R.string.reset_password_content,
                        textSize = 16
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = email,
                        placeHolder = R.string.enter_email,
                        state = if (resetPasswordEvents == ResetPasswordEvents.NotRegisterEmail || resetPasswordEvents == ResetPasswordEvents.DuplicatedEmail) TextFieldState.ERROR else emailState,
                        keyboardType = KeyboardType.Email,
                        maxLength = 50,
                        errorMessage = when (resetPasswordEvents) {
                            ResetPasswordEvents.DuplicatedEmail -> R.string.duplicated_email
                            ResetPasswordEvents.NotRegisterEmail -> R.string.not_register_email
                            else -> R.string.incorrect_email_format
                        },
                        onChangeText = { newValue ->
                            val newEmail = newValue.removeSpace() ?: ""
                            setEmail(newEmail)
                        }
                    )
                }
                Column {
                    CustomFilledButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onClickSendEmailButton,
                        enabled = emailState == TextFieldState.CONFIRM && resetPasswordEvents != ResetPasswordEvents.NotRegisterEmail && resetPasswordEvents != ResetPasswordEvents.DuplicatedEmail,
                        text = R.string.send_button,
                        textSize = 14,
                        focusManager = focusManager
                    )
                    if (isSignUp) {
                        Spacer(modifier = Modifier.padding(top = 16.dp))
                        Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
                            CustomText(
                                value = stringResource(id = R.string.signin_email),
                                textSize = 12,
                                textColor = Color.grey_400
                            )
                            Spacer(modifier = Modifier.padding(start = 3.dp))
                            CustomText(
                                modifier = Modifier.clickable {
                                    onClickBackButton()
                                },
                                value = R.string.login,
                                textSize = 12,
                                textColor = Color.grey_400,
                                isBold = true,
                                isUnderline = true
                            )
                        }
                    }
                }
            }
        }

        if (resetPasswordEvents == ResetPasswordEvents.ExceededEmailVerification) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.grey_900_alpha_40)
                    .clickable(enabled = false) {}
            ) {
                CustomAlertDialog(
                    modifier = Modifier.align(Alignment.Center),
                    value = if (isSignUp) R.string.sign_up_exceeded_email_verification else R.string.reset_password_exceeded_email_verification,
                    buttonString = arrayListOf(R.string.confirm),
                    onClickButton = arrayListOf(onClickAlert)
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
fun PreviewCheckEmailVerificationScreen() {
    SendEmailScreen(isSignUp = true, email = "", emailState = TextFieldState.ACTIVE, resetPasswordEvents = ResetPasswordEvents.Init, {}, {}, {}, {})
}