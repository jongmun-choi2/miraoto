package com.illuminarean.miraoto.view

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomAlertDialog
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.viewmodel.ResetPasswordEvents

@Composable
fun SendEmailScreen(
    isSignUp: Boolean,
    email: String,
    events: ResetPasswordEvents,
    checkResetEmail: (Boolean) -> Unit,
    confirmResetEmail: () -> Unit,
    onClickBackButton: () -> Unit,
    onClickAlert: (ResetPasswordEvents) -> Unit
) {
    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.white)
                .safeContentPadding()
        ) {
            CustomHeader(
                headerTitle = R.string.reset_password,
                headerIconType = HeaderIconType.ARROW,
                onClick = onClickBackButton
            )
            Column(
                modifier = Modifier
                    .padding(top = 56.dp, start = 20.dp, bottom = 40.dp, end = 20.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_round_check),
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomText(
                        value = R.string.reset_pw_send_email_content,
                        textSize = 16,
                        textAlign = TextAlign.Center,
                        isBold = true
                    )
                    Spacer(
                        modifier = Modifier.padding(top = 32.dp)
                    )
                    CustomText(
                        modifier = Modifier
                            .background(
                                Color.text_background, RoundedCornerShape(8)
                            )
                            .padding(vertical = 14.dp)
                            .fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        value = email,
                        textSize = 14,
                    )
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    CustomText(
                        value = R.string.reset_pw_send_email_limit_20,
                        textSize = 14,
                        textColor = Color.grey_300
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CustomFilledButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            confirmResetEmail()
                        },
                        enabled = true,
                        text = R.string.set_new_password,
                        textSize = 14
                    )
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    CustomText(
                        modifier = Modifier.clickable {
                            checkResetEmail(true)
                        },
                        value = R.string.resend,
                        textSize = 12,
                        textColor = Color.grey_400,
                        isUnderline = true
                    )
                }
            }
        }

        if (events == ResetPasswordEvents.NotConfirmEmail || events == ResetPasswordEvents.ResendEmail || events == ResetPasswordEvents.ClickClose) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.grey_900_alpha_40)
            ) {
                CustomAlertDialog(
                    modifier = Modifier.align(Alignment.Center),
                    value = when (events) {
                        ResetPasswordEvents.NotConfirmEmail -> R.string.not_confirm_email
                        ResetPasswordEvents.ResendEmail -> R.string.resend_email
                        else -> R.string.reset_password_settings
                    },
                    buttonString = if (events == ResetPasswordEvents.ClickClose) arrayListOf(
                        stringResource(id = R.string.cancel, R.string.confirm)
                    ) else arrayListOf(
                        stringResource(id = R.string.confirm)
                    ),
                    onClickButton = if (events == ResetPasswordEvents.ClickClose) arrayListOf(
                        { onClickAlert(ResetPasswordEvents.Init) }, { onClickAlert(ResetPasswordEvents.MoveToLogin) }
                    ) else arrayListOf({ onClickAlert(ResetPasswordEvents.Init) })
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewSendEmailScreen() {
    SendEmailScreen(
        isSignUp = false,
        email = "test@illuminarean.com",
        events = ResetPasswordEvents.Init,
        checkResetEmail = { },
        confirmResetEmail = {},
        onClickBackButton = {},
        onClickAlert = {}
    )
}