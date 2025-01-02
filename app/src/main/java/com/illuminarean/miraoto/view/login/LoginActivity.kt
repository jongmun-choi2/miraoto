package com.illuminarean.miraoto.view.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.illuminarean.miraoto.LoginNavHost
import com.illuminarean.miraoto.view.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginNavHost(
                moveMainScreen = { moveMainActivity() },
                appFinish = { finish() }
            )
        }
    }

    private fun moveMainActivity() {
        finish()
    }
}
