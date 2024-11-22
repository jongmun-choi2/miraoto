package com.illuminarean.miraoto.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.ui.theme.Color
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(moveLoginScreen: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.grey_700)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_miraoto),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.Center)
        )
    }

    LaunchedEffect(Unit) {
        delay(2000)
        moveLoginScreen()
    }
}

@Preview
@Composable
fun PreviewSplashScreen() {
    SplashScreen {}
}