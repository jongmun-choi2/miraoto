package com.illuminarean.miraoto.view.login

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.illuminarean.miraoto.LoginNavHost
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.view.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN, R.anim.page_slide_right_enter, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_right_enter, R.anim.page_slide_none)
        }

        enableEdgeToEdge()
        setContent {
            LoginNavHost(
                moveMainScreen = {
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    setResult(RESULT_OK, intent)
                    finish()
                },
                onClickBackButton = {
                    finish()
                }
            )
        }
    }

    override fun finish() {
        super.finish()
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE, R.anim.page_slide_down_exit, R.anim.page_slide_none)
        } else  {
            overridePendingTransition(R.anim.page_slide_none, R.anim.page_slide_down_exit)
        }
    }
}
