package com.illuminarean.miraoto.view.mypage

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.viewmodel.UserEvents
import com.illuminarean.miraoto.viewmodel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChangePasswordActivity: ComponentActivity() {

    private val userViewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, R.anim.page_slide_right_enter, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_right_enter, R.anim.page_slide_none)
        }

        enableEdgeToEdge()

        lifecycleScope.launch {
            userViewModel.userEvents.collect {
                if (it == UserEvents.SuccessEditUserData) {
                    val intent = Intent(this@ChangePasswordActivity, ManageAccountActivity::class.java)
                    setResult(RESULT_OK, intent)
                    finish()
                }
            }
        }

        setContent {
            val passwordData = userViewModel.passwordData.collectAsStateWithLifecycle()
            val passwordState = userViewModel.passwordTextFieldState.collectAsStateWithLifecycle()
            val passwordEvents = userViewModel.userEvents.collectAsStateWithLifecycle(UserEvents.Init)
            ChangePasswordScreen (
                passwordData = passwordData.value,
                passwordTextFieldState = passwordState.value,
                changePasswordData = {
                    userViewModel.setPasswordData(it)
                    userViewModel.setPasswordTextFieldState()
                    userViewModel.setUserEvents(UserEvents.Init)
                                     },
                passwordEvents = passwordEvents.value,
                onClickClose = { finish() },
                setPassword = userViewModel::changePassword
            )
        }
    }

    override fun finish() {
        super.finish()
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE, R.anim.page_slide_left_exit, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_none, R.anim.page_slide_left_exit)
        }
    }
}