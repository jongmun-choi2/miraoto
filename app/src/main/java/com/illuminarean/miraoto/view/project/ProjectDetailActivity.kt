package com.illuminarean.miraoto.view.project

import android.content.Intent
import android.os.Bundle
import android.view.ViewTreeObserver
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.constraintlayout.widget.ConstraintSet.WRAP_CONTENT
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivityProjectDetailBinding
import com.illuminarean.miraoto.entries.ProjectState
import com.illuminarean.miraoto.utils.Utils
import com.illuminarean.miraoto.utils.Utils.decimalText
import com.illuminarean.miraoto.utils.Utils.lastDateWithText
import com.illuminarean.miraoto.utils.Utils.raisedAmountText
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import com.illuminarean.miraoto.view.bottomsheet.BaseBottomSheet
import com.illuminarean.miraoto.view.bottomsheet.ProjectBottomSheet
import com.illuminarean.miraoto.view.gacha.GachaActivity
import com.illuminarean.miraoto.view.login.LoginActivity
import com.illuminarean.miraoto.viewmodel.ProjectViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProjectDetailBinding
    private var isExpended = false
    private lateinit var loginInProjectLauncher: ActivityResultLauncher<Intent>
    private val viewModel : ProjectViewModel by viewModels<ProjectViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (android.os.Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(android.app.Activity.OVERRIDE_TRANSITION_OPEN, R.anim.page_slide_right_enter, R.anim.page_slide_none)
        } else {
            overridePendingTransition(R.anim.page_slide_right_enter, R.anim.page_slide_none)
        }

        binding = DataBindingUtil.setContentView(this, R.layout.activity_project_detail)

        binding.btnCaution.tvMenuTitle.text = getString(R.string.caution_title)
        binding.btnEvent.tvMenuTitle.text = getString(R.string.event_title)

        setStatusBar(binding.root)
        setFlow()
        setOnClickListener()

        viewModel.getProjectDetail(intent.getIntExtra("projectId", 0))

        loginInProjectLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                setResult(RESULT_OK)
            }
        }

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
    }

    private fun setOnClickListener() {
        binding.header.btnLeftBtn.setOnClickListener {
            finish()
        }

        binding.btnPay.setOnClickListener {
            if(MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) {
                val payBottomSheet = ProjectBottomSheet(object : BaseBottomSheet.OnClickListener {
                    override fun onClick(id: Int) {
                        when (id) {
                            R.id.btnPay -> {
                                // 결제 버튼 클릭시 로직 필요
                                val intent = Intent(this@ProjectDetailActivity, GachaActivity::class.java)
                                startActivity(intent)
                            }

                            else -> {
                                return
                            }
                        }
                    }
                }, viewModel.getProjectDetailInfo())

                payBottomSheet.show(supportFragmentManager, payBottomSheet.tag)
            } else {
                val intent = Intent(this, LoginActivity::class.java)
                loginInProjectLauncher.launch(intent)
            }
        }
    }

    private fun setFlow() {
        lifecycleScope.launch {
            viewModel.projectDetail.collect() { detail ->
                if(detail.id == -1) return@collect
                Glide.with(binding.ivProjectImage).load(detail.thumbnailUrl).into(binding.ivProjectImage)
                binding.layoutProjectInfo.tvProjectStatus.setText(ProjectState.valueOf(detail.status).getTextResource())
                binding.layoutProjectInfo.tvProjectStatus.setBackgroundResource(ProjectState.valueOf(detail.status).getBackgroundResource())
                binding.layoutProjectInfo.tvProjectName.text = detail.name
                binding.layoutProjectInfo.tvRaisedPerOne.decimalText(detail.unitPrice)
                binding.layoutProjectInfo.tvLastDateTime.lastDateWithText(detail.endDateTime, true)
                binding.layoutProjectInfo.tvCurrentRaised.raisedAmountText(detail.raised_amount, detail.target_amount)
                binding.layoutProjectInfo.tvTotalAmountRaised.decimalText(detail.target_amount)

                Glide.with(binding.layoutArtistInfo.ivArtistProfile).load(detail.artist.profileImageUrl).into(binding.layoutArtistInfo.ivArtistProfile)
                binding.layoutArtistInfo.tvArtistName.text = detail.artist.name
                binding.layoutArtistInfo.tvArtistNickName.text = detail.artist.subName
                binding.layoutArtistInfo.tvIntroduceArtist.text = detail.artist.description
                binding.layoutArtistInfo.tvArtistMessage.text = detail.artist.message

                if(detail.description != null) binding.projectDetailInfo.loadData(detail.description!!, "text/html", "UTF-8")
            }
        }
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