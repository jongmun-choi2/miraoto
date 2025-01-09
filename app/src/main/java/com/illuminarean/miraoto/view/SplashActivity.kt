package com.illuminarean.miraoto.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.illuminarean.miraoto.BuildConfig
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivitySplashBinding
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.main.MainActivity
import com.illuminarean.miraoto.viewmodel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_splash)
        binding.lifecycleOwner = this
        setStatusBar(binding.root)

        lifecycleScope.launch {
            initRemoteConfig()
            initCollection()
        }
    }

    private fun moveMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun initCollection() {
        lifecycleScope.launch {
            viewModel.userData.collect {
                if(it.isInit) moveMainActivity()
            }
        }
    }

    private fun initRemoteConfig() {
        val firebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
        val firebaseRemoteConfigSettings = FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(1).build()
        firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettings)
        firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener { task ->
            if(task.isSuccessful) {
                val lastVersionCode = firebaseRemoteConfig.getString(BuildConfig.VERSION_CODE_KEY).toInt()
                val isEssential = firebaseRemoteConfig.getBoolean(BuildConfig.ESSENTIAL_KEY)
                val lastVersionName = firebaseRemoteConfig.getString(BuildConfig.VERSION_NAME_KEY)
                val splitLastVersionName = lastVersionName.split(".")
                val splitCurrentVersionName = BuildConfig.VERSION_NAME.split(".")
                if(lastVersionCode > BuildConfig.VERSION_CODE) {
//                    UpdateDialog(this@SplashActivity, isEssential, { Utils.moveStore(this) }, { if(isEssential) { finish() } else { moveMainActivity() } }).show()
                    Toast.makeText(this@SplashActivity, "업데이트가 있어요", Toast.LENGTH_SHORT).show()
                }else if(splitLastVersionName[0] > splitCurrentVersionName[0] || splitLastVersionName[1] > splitCurrentVersionName[1] || splitLastVersionName[2] > splitCurrentVersionName[2]) {
                    Toast.makeText(this@SplashActivity, "필수 업데이트가 있어요", Toast.LENGTH_SHORT).show()
                }
                else {
                    viewModel.getUserData()
                }
            }
            else {
                viewModel.getUserData()
            }
        }
    }
}