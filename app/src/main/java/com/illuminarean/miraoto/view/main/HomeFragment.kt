package com.illuminarean.miraoto.view.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.illuminarean.miraoto.databinding.HomeFragmentBinding
import com.illuminarean.miraoto.view.card.CardViewerActivity
import com.illuminarean.miraoto.view.login.LoginActivity
import com.illuminarean.miraoto.view.project.ProjectDetailActivity

class HomeFragment : Fragment() {
    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        HomeFragmentBinding.inflate(layoutInflater)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding.lifecycleOwner = this
        binding.header.isClose = false
        binding.header.isBtnHidden = true
        binding.header.title = "홈"

        binding.btnProjectDetail.setOnClickListener {
            startActivity(Intent(activity, CardViewerActivity::class.java))
        }

        return binding.root
    }
}