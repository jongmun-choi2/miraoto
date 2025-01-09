package com.illuminarean.miraoto.view.mypage

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.BuildConfig
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.LayoutAppInfoBinding
import com.illuminarean.miraoto.utils.Utils.dpToPx
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivide

class AppInfoActivity : AppCompatActivity() {

    private lateinit var binding : LayoutAppInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (android.os.Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(android.app.Activity.OVERRIDE_TRANSITION_OPEN, R.anim.page_slide_right_enter, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_right_enter, R.anim.page_slide_none)
        }

        binding = DataBindingUtil.setContentView(this, R.layout.layout_app_info)
        setStatusBar(binding.root)
        binding.header.isClose = false
        binding.header.title = getString(R.string.app_info_title)
        binding.header.isBtnHidden = false

        binding.isUpdate = false
        binding.appVersion = "Ver${BuildConfig.VERSION_NAME}"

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
        binding.rvAppInfoMenu.addItemDecoration(RecyclerDecorationDivide(dpToPx(this, 24F)))
    }

    override fun finish() {
        super.finish()
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(android.app.Activity.OVERRIDE_TRANSITION_CLOSE, R.anim.page_slide_left_exit, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_none, R.anim.page_slide_left_exit)
        }
    }
}