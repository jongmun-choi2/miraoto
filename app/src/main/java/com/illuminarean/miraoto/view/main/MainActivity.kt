package com.illuminarean.miraoto.view.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MainViewPagerAdapter
import com.illuminarean.miraoto.databinding.MainActivityBinding
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.card.CardListFragment
import com.illuminarean.miraoto.view.login.LoginActivity
import com.illuminarean.miraoto.view.mypage.MyPageFragment
import com.illuminarean.miraoto.view.project.ProjectListFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: MainActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.main_activity)
        binding.lifecycleOwner = this
        setStatusBar(binding.root)
        initAdapter()
        setTabLayout()

    }

    private fun initAdapter() {
        val fragmentList = ArrayList<Fragment>()
        fragmentList.add(HomeFragment())
        fragmentList.add(ProjectListFragment())
        fragmentList.add(CardListFragment())
        fragmentList.add(MyPageFragment())

        binding.contentView.adapter = MainViewPagerAdapter(fragmentList, this)
    }

    private fun setTabLayout() {
        val iconList = resources.obtainTypedArray(R.array.main_tab_icon_list)
        TabLayoutMediator(binding.tabLayout, binding.contentView) { tab, position ->
            tab.setIcon(iconList.getDrawable(position))
        }.attach()

        iconList.recycle()
    }

    private fun moveLoginActivity() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }
}
