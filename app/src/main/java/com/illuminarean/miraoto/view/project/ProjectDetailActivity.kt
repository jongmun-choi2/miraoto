package com.illuminarean.miraoto.view.project

import android.os.Bundle
import android.view.ViewTreeObserver
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.constraintlayout.widget.ConstraintSet.WRAP_CONTENT
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivityProjectDetailBinding
import com.illuminarean.miraoto.databinding.BottomPayProjectBinding
import com.illuminarean.miraoto.utils.Utils
import com.illuminarean.miraoto.view.bottomsheet.BaseBottomSheet
import com.illuminarean.miraoto.view.bottomsheet.ProjectBottomSheet

class ProjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProjectDetailBinding
    private var isExpended = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_project_detail)

        binding.projectDetailInfo.loadUrl("https://m.naver.com")

        binding.btnCaution.tvMenuTitle.text = getString(R.string.caution_title)
        binding.btnEvent.tvMenuTitle.text = getString(R.string.event_title)

        binding.projectDetailInfo.viewTreeObserver.addOnGlobalLayoutListener (object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {

                if (isExpended || binding.projectDetailInfo.measuredHeight < Utils.dpToPx(this@ProjectDetailActivity, 400f)) {
                    binding.layoutMoreBtn.isVisible = false
                } else {
                    binding.layoutMoreBtn.isVisible = true
                    binding.layoutMoreBtn.setOnClickListener {
                        isExpended = true
                        val constraintSet = ConstraintSet()
                        constraintSet.clone(binding.layoutProjectDetail) //부모뷰  Constraint 정보 복사
                        constraintSet.constrainMaxHeight(
                            binding.projectDetailInfo.id,
                            WRAP_CONTENT
                        ) //새로운 Constraint 정보 등록, 자식 뷰 원하는 Max 높이 설정
                        constraintSet.applyTo(binding.layoutProjectDetail) //새로 만든 ConstraintSet 부모 ContraintSet에 적용

                    }
                }
            }
        })

        binding.btnPay.setOnClickListener {
            val payBottomSheet = ProjectBottomSheet(object : BaseBottomSheet.OnClickListener {
                override fun onClick(id : Int) {
                    when (id) {
                        R.id.btnPay -> {
                            // 결제 버튼 클릭시 로직 필요
                        }
                        else -> {
                            return
                        }
                    }
                }
            })

            payBottomSheet.show(supportFragmentManager, payBottomSheet.tag)
        }
    }
}