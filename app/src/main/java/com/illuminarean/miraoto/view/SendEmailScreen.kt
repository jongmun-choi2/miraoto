package com.illuminarean.miraoto.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SendEmailScreen(
    isSignUp: Boolean,
    onClickBackButton: () -> Unit
) {
}

@Preview
@Composable
fun PreviewSendEmailScreen() {
    SendEmailScreen(true) {}
}