package com.illuminarean.miraoto.view.bottomsheet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.BottomPayProjectBinding

class ProjectBottomSheet(private val listener : BaseBottomSheet.OnClickListener) : BaseBottomSheet(), OnClickListener {
    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        BottomPayProjectBinding.inflate(layoutInflater)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding.header.title = getString(R.string.pay_bottom_sheet_title)
        binding.header.isClose = true
        binding.header.isBtnHidden = false

        initButton()

        return binding.root
    }

    private fun initButton() {
        binding.btnPay.setOnClickListener(this)
        binding.header.btnLeftBtn.setOnClickListener(this)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onClick(v: View?) {
        v.let { v ->
            when (v?.id) {
                R.id.btnPay -> {
                    listener.onClick(v.id)
                    dismiss()
                }
                R.id.btnLeftBtn -> {
                    dismiss()
                }
            }
        }

    }
}