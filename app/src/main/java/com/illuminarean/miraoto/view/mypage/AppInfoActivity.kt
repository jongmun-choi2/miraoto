package com.illuminarean.miraoto.view.mypage

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.LayoutAppInfoBinding
import com.illuminarean.miraoto.utils.Utils.setStatusBar

class AppInfoActivity : AppCompatActivity() {

    private lateinit var binding : LayoutAppInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.layout_app_info)
        setStatusBar(binding.root)
        binding.header.isClose = true
        binding.header.title = getString(R.string.app_info_title)
        binding.header.isBtnHidden = false

        binding.header.btnLeftBtn.setOnClickListener {
            finish()
        }
    }
}