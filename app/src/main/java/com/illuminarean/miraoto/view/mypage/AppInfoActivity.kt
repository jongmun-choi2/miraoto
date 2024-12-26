package com.illuminarean.miraoto.view.mypage

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.BuildConfig
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.LayoutAppInfoBinding
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivideHeight

class AppInfoActivity : AppCompatActivity() {

    private lateinit var binding : LayoutAppInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.layout_app_info)
        setStatusBar(binding.root)
        binding.header.isClose = true
        binding.header.title = getString(R.string.app_info_title)
        binding.header.isBtnHidden = false

        binding.isUpdate = false
        binding.appVersion = BuildConfig.VERSION_NAME

        binding.header.btnLeftBtn.setOnClickListener {
            finish()
        }

        setMenuList()
    }

    private fun setMenuList() {
        val menuUnitArray = arrayListOf<Pair<String,(() -> Unit)>>()
        resources.getStringArray(R.array.app_info_menu_list).forEach {
            when(it) {
                getString(R.string.term_service) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.privacy_protect) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.specific_transaction) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.open_license) -> {
                    menuUnitArray.add(Pair(it) {})
                }
            }
        }

        val adapter =  MyPageMenuAdapter()
        adapter.submitList(menuUnitArray)

        binding.rvAppInfoMenu.adapter = adapter
        binding.rvAppInfoMenu.addItemDecoration(RecyclerDecorationDivideHeight(24))
    }

}