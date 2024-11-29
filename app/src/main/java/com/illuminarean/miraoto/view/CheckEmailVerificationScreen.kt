package com.illuminarean.miraoto.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.viewmodel.LoginViewModel

@Composable
fun CheckEmailVerificationScreen(
    isSignUp: Boolean,
    onClickBackButton: () -> Unit,
    onClickSendEmailButton: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val email: String by viewModel.email.collectAsStateWithLifecycle()
    val loginTextFieldState: Pair<TextFieldState, TextFieldState> by viewModel.loginTextFieldState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeContentPadding()
    ) {
        CustomHeader(
            headerTitle = R.string.reset_password,
            headerIconType = HeaderIconType.ARROW,
            onClick = {  onClickBackButton() }
        )
        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 40.dp)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                CustomText(
                    value = stringResource(id = if (isSignUp) R.string.signup_email_content else R.string.reset_password_content),
                    textSize = 16
                )
                Spacer(modifier = Modifier.padding(top = 32.dp))
                CustomOutlinedTextField(
                    value = email,
                    placeHolder = R.string.enter_email,
                    state = loginTextFieldState.first,
                    onChangeText = {

                    }
                )
            }
            Column {
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {

                    },
                    enabled = loginTextFieldState.first == TextFieldState.CONFIRM,
                    text = R.string.send_button,
                    textSize = 14
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewCheckEmailVerificationScreen() {
    CheckEmailVerificationScreen(isSignUp = true, {}, {})
}