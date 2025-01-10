package com.illuminarean.miraoto.view.mypage

import CommonAlertDialog
import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.ActivityManageAccountBinding
import com.illuminarean.miraoto.utils.Utils.EDIT_USER_INFO
import com.illuminarean.miraoto.utils.Utils.LOGOUT
import com.illuminarean.miraoto.utils.Utils.dpToPx
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.utils.Utils.showSnackBar
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivide
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ManageAccountActivity : AppCompatActivity() {
    private lateinit var binding: ActivityManageAccountBinding
    private var dialog: CommonAlertDialog? = null

    private val successEditUserDataLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            showSnackBar(binding.root, window, R.string.success_edit_user_data)
            setResult(EDIT_USER_INFO)
        }
    }

    private val successChangePasswordLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            showSnackBar(binding.root, window, R.string.success_edit_password)
        }
    }

    private val successManageDeliveryAddressLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            showSnackBar(binding.root, window, R.string.success_manage_delivery_address)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN, R.anim.page_slide_right_enter, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_right_enter, R.anim.page_slide_none)
        }

        binding = DataBindingUtil.setContentView(this, R.layout.activity_manage_account)
        setStatusBar(binding.root)
        binding.header.isClose = false
        binding.header.title = getString(R.string.manage_account)

        setOnClickListener()
        setMenuList()
    }

    private fun setMenuList() {
        val menuUnitArray = arrayListOf<Pair<String, (() -> Unit)>>()
        resources.getStringArray(R.array.manage_account_menu_list).forEach {
            when (it) {
                getString(R.string.user_info) -> {
                    menuUnitArray.add(Pair(it) {
                        val intent = Intent(this, EditPersonalInfoActivity::class.java)
                        successEditUserDataLauncher.launch(intent)
                    })
                }

                getString(R.string.change_password) -> {
                    menuUnitArray.add(Pair(it) {
                        val intent = Intent(this, ChangePasswordActivity::class.java)
                        successChangePasswordLauncher.launch(intent)
                    })
                }

                getString(R.string.manage_delivery_address) -> {
                    menuUnitArray.add(Pair(it) {
                        val intent = Intent(this, ManageDeliveryAddressActivity::class.java)
                        successManageDeliveryAddressLauncher.launch(intent)
                    })
                }
            }
        }

        val adapter = MyPageMenuAdapter()
        adapter.submitList(menuUnitArray)

        binding.rvManuAccountInfoMenu.adapter = adapter
        binding.rvManuAccountInfoMenu.addItemDecoration(RecyclerDecorationDivide(dpToPx(this, 24)))
    }

    private fun setOnClickListener() {
        binding.header.btnLeftBtn.setOnClickListener {
            finish()
        }

        binding.btnLogout.setOnClickListener {
            dialog = CommonAlertDialog(context = this@ManageAccountActivity, textResource = R.string.logout_content, isShowCancelBtn = true) {
                MiraotoEncryptedSharedPreferencesHelper.removeData()
                setResult(LOGOUT)
                finish()
            }
            dialog!!.show()
        }
    }

    override fun finish() {
        super.finish()
        if (dialog != null && dialog!!.isShowing) dialog!!.dismiss()

        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE, R.anim.page_slide_left_exit, R.anim.page_slide_none)
        } else  {
            overridePendingTransition(R.anim.page_slide_none, R.anim.page_slide_left_exit)
        }
    }
}