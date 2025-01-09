package com.illuminarean.miraoto.view.bottomsheet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.BottomPayProjectBinding
import com.illuminarean.miraoto.model.ProjectDetailResponse
import com.illuminarean.miraoto.utils.Utils.decimalText
import com.illuminarean.miraoto.utils.Utils.decimalTotalPrice

class ProjectBottomSheet(private val listener : BaseBottomSheet.OnClickListener, val projectDetailInfo : ProjectDetailResponse) : BaseBottomSheet(), OnClickListener {
    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        BottomPayProjectBinding.inflate(layoutInflater)
    }

    private var payCount = 1
    private var maxPayCount = (projectDetailInfo.target_amount/projectDetailInfo.unitPrice).toInt()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding.header.title = getString(R.string.pay_bottom_sheet_title)
        binding.header.isClose = true
        binding.header.isBtnHidden = false

        binding.tvPrice.decimalText(projectDetailInfo.unitPrice)
        binding.tvProjectTitle.text = projectDetailInfo.name
        binding.tvTotalPrice.decimalTotalPrice(projectDetailInfo.unitPrice*payCount)
        initButton()

        return binding.root
    }

    private fun initButton() {
        binding.btnPay.setOnClickListener(this)
        binding.header.btnLeftBtn.setOnClickListener(this)
        binding.btnPlus.setOnClickListener(this)
        binding.btnMinus.setOnClickListener(this)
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
                R.id.btnPlus -> {
                    if(maxPayCount == payCount) return
                    payCount+=1
                    setTotalPrice()
                }
                R.id.btnMinus -> {
                    if(payCount == 1) return
                    payCount-=1
                    setTotalPrice()
                }
            }
        }

    }

    private fun setTotalPrice() {
        binding.tvPayCount.text = "${payCount}"
        binding.tvTotalPrice.decimalTotalPrice(projectDetailInfo.unitPrice*payCount)
    }
}