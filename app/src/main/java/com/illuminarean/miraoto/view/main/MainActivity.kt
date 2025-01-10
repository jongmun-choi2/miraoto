package com.illuminarean.miraoto.view.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MainViewPagerAdapter
import com.illuminarean.miraoto.databinding.MainActivityBinding
import com.illuminarean.miraoto.utils.Utils.EDIT_USER_INFO
import com.illuminarean.miraoto.utils.Utils.LOGOUT
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.card.CardListFragment
import com.illuminarean.miraoto.view.mypage.ManageAccountActivity
import com.illuminarean.miraoto.view.mypage.MyPageFragment
import com.illuminarean.miraoto.view.project.ProjectDetailActivity
import com.illuminarean.miraoto.view.project.ProjectListFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: MainActivityBinding

    private lateinit var userInfoLauncher: ActivityResultLauncher<Intent>
    private lateinit var projectListLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.main_activity)
        binding.lifecycleOwner = this
        setStatusBar(binding.root)
        initAdapter()
        setTabLayout()

        userInfoLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val fragment = supportFragmentManager.fragments.last() as MyPageFragment
            when(result.resultCode) {
                LOGOUT -> {
                    moveViewPager(0)
                    fragment.updateUserData()
                }
                EDIT_USER_INFO -> {
                    fragment.updateUserData()
                }
            }
        }

        // 프로젝트 상세에서 로그인 시 유저 데이터 갱신
        projectListLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val fragment = supportFragmentManager.fragments.last() as MyPageFragment
            if (result.resultCode == RESULT_OK) {
                fragment.getUserData()
            }
        }
    }

    private fun initAdapter() {
        val fragmentList = ArrayList<Fragment>()
        fragmentList.add(HomeFragment())
        fragmentList.add(ProjectListFragment())
        fragmentList.add(CardListFragment())
        fragmentList.add(MyPageFragment())

        binding.contentView.adapter = MainViewPagerAdapter(fragmentList, this)
        binding.contentView.offscreenPageLimit = 4
    }

    private fun setTabLayout() {
        val iconList = resources.obtainTypedArray(R.array.main_tab_icon_list)
        TabLayoutMediator(binding.tabLayout, binding.contentView) { tab, position ->
            tab.setIcon(iconList.getDrawable(position))
        }.attach()

        iconList.recycle()
    }

    fun moveManageAccountActivity() {
        val intent = Intent(this, ManageAccountActivity::class.java)
        userInfoLauncher.launch(intent)
    }

    fun moveProjectDetailActivity(id: Int) {
        val intent = Intent(this, ProjectDetailActivity::class.java)
        intent.putExtra("projectId", id)
        projectListLauncher.launch(intent)
    }

    fun moveViewPager(pagePosition: Int) {
        binding.tabLayout.getTabAt(pagePosition)?.select()
    }
}
