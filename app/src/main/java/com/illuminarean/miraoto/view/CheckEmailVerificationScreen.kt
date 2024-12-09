package com.illuminarean.miraoto.view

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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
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
import com.illuminarean.miraoto.viewmodel.ResetPasswordEvents
import com.illuminarean.miraoto.viewmodel.ResetPasswordViewModel

@Composable
fun CheckEmailVerificationScreen(
    isSignUp: Boolean,
    onClickBackButton: () -> Unit,
    onClickSendEmailButton: () -> Unit,
    viewModel: ResetPasswordViewModel = hiltViewModel()
) {
    val focusManager = LocalFocusManager.current

    val email: String by viewModel.email.collectAsStateWithLifecycle()
    val emailState: TextFieldState by viewModel.emailState.collectAsStateWithLifecycle()
    val resetPasswordEvents: ResetPasswordEvents by viewModel.resetPasswordEvents.collectAsStateWithLifecycle(ResetPasswordEvents.Init)

    when(resetPasswordEvents) {
        ResetPasswordEvents.SendEmail -> {
            onClickSendEmailButton()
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
            CustomHeader(
                headerTitle = if (isSignUp) R.string.email_sign_up else R.string.reset_password,
                headerIconType = HeaderIconType.ARROW,
                onClick = {
                    onClickBackButton()
                }
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 40.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    CustomText(
                        value = if (isSignUp) R.string.signup_email_content else R.string.reset_password_content,
                        textSize = 16
                    )
                    Spacer(modifier = Modifier.padding(top = 32.dp))
                    CustomOutlinedTextField(
                        value = email,
                        placeHolder = R.string.enter_email,
                        state = if (resetPasswordEvents == ResetPasswordEvents.NotRegisterEmail || resetPasswordEvents == ResetPasswordEvents.DuplicatedEmail) TextFieldState.ERROR else emailState,
                        keyboardType = KeyboardType.Email,
                        errorMessage = when (resetPasswordEvents) {
                            ResetPasswordEvents.DuplicatedEmail -> R.string.duplicated_email
                            ResetPasswordEvents.NotRegisterEmail -> R.string.not_register_email
                            else -> R.string.incorrect_email_format
                        },
                        onChangeText = { newValue ->
                            val newEmail = newValue.removeSpace() ?: ""
                            viewModel.setResetPasswordEvents(ResetPasswordEvents.Init)
                            viewModel.setEmail(newEmail)
                            viewModel.setEmailState(newEmail)
                        }
                    )
                }
                Column {
                    CustomFilledButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            focusManager.clearFocus()
                            if (isSignUp) viewModel.sendEmailToSignUp() else viewModel.checkResetEmail()
                        },
                        enabled = emailState == TextFieldState.CONFIRM && resetPasswordEvents != ResetPasswordEvents.NotRegisterEmail && resetPasswordEvents != ResetPasswordEvents.DuplicatedEmail,
                        text = R.string.send_button,
                        textSize = 14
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
                    .clickable(enabled = false, onClickLabel = null, role = null, onClick = {})
            ) {
                CustomAlertDialog(
                    modifier = Modifier.align(Alignment.Center),
                    value = R.string.exceeded_email_verification,
                    buttonString = arrayListOf(R.string.confirm),
                    onClickButton = arrayListOf(
                        { viewModel.setResetPasswordEvents(ResetPasswordEvents.Init) }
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
fun PreviewCheckEmailVerificationScreen() {
    CheckEmailVerificationScreen(isSignUp = true, {}, {})
}