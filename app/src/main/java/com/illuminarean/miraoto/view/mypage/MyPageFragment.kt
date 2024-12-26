package com.illuminarean.miraoto.view.mypage

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.MypageFragmentBinding
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivideHeight

class MyPageFragment : Fragment() {

    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        MypageFragmentBinding.inflate(layoutInflater)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding.header.isClose = false
        binding.header.isBtnHidden = true
        binding.header.title = getString(R.string.my_page_title)
        binding.layoutUserInfo.user = User(id = -1, name = "", email = "")
        setMenuList()

        return binding.root
    }

    private fun setMenuList() {
        val menuUnitArray = arrayListOf<Pair<String,(() -> Unit)>>()
        resources.getStringArray(R.array.my_page_menu_list).forEach {
            when(it) {
                getString(R.string.event_list_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.notice_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.faq_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.contact_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.app_info_title) -> {
                    menuUnitArray.add(Pair(it)
                    {
                        startActivity(Intent(context, AppInfoActivity::class.java))
                    })
                }
            }
        }

        val adapter =  MyPageMenuAdapter()
        adapter.submitList(menuUnitArray)

        binding.rvMenuList.adapter = adapter
        binding.rvMenuList.addItemDecoration(RecyclerDecorationDivideHeight(24))
    }
}