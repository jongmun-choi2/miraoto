package com.illuminarean.miraoto.view.mypage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.MypageFragmentBinding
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

        val adapter =  MyPageMenuAdapter()
        adapter.submitList(context?.resources?.getStringArray(R.array.my_page_menu_list)?.toMutableList())

        binding.rvMenuList.adapter = adapter
        binding.rvMenuList.addItemDecoration(RecyclerDecorationDivideHeight(24))

        return binding.root
    }
}