package com.illuminarean.miraoto.view.mypage

import android.app.ActivityManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivityManageAccountBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ManageAccountActivity : AppCompatActivity() {
    private lateinit var binding : ActivityManageAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_manage_account)

        binding.header.btnLeftBtn.setOnClickListener {
            finish()
        }

    }
}