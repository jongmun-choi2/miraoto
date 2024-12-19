package com.illuminarean.miraoto.view.login

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomText

@Composable
fun LoginSuccessScreen(
    isSignUp: Boolean,
    onClickButton: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .safeContentPadding()
    ) {
        Column(
            modifier = Modifier
                .padding(top = 104.dp, start = 20.dp, bottom = 40.dp, end = 20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_round_check),
                    contentDescription = null
                )
                Spacer(modifier = Modifier.padding(top = 24.dp))
                CustomText(
                    value = stringResource(id = if (isSignUp) R.string.signup_completed_content else R.string.reset_pw_completed_content),
                    textSize = 16,
                    textAlign = TextAlign.Center,
                    isBold = true
                )
            }
            CustomFilledButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onClickButton() },
                enabled = true,
                text = if (isSignUp) R.string.go_to_home else R.string.login,
                textSize = 14
            )
        }
    }

    BackHandler {
        onClickButton()
    }
}

@Preview
@Composable
fun PreviewSuccessScreen() {
    LoginSuccessScreen(false) {}
}