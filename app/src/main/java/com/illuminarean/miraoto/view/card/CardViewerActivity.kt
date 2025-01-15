package com.illuminarean.miraoto.view.card

import android.graphics.Outline
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivityCardViewerBinding
import dagger.hilt.android.AndroidEntryPoint
import eightbitlab.com.blurview.BlurAlgorithm
import eightbitlab.com.blurview.RenderEffectBlur
import eightbitlab.com.blurview.RenderScriptBlur


@AndroidEntryPoint
class CardViewerActivity : AppCompatActivity() {

    private lateinit var binding : ActivityCardViewerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_card_viewer)

        val windowBackground = window.decorView.background
        with(binding.blurViewBackground) {
            setupWith(binding.root as ViewGroup, getBlurAlgorithm())
                .setFrameClearDrawable(windowBackground)
                .setBlurRadius(25f)
                .setBlurAutoUpdate(true)
        }

    }

    private fun getBlurAlgorithm(): BlurAlgorithm {
        val algorithm = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            RenderEffectBlur()
        } else {
            RenderScriptBlur(this)
        }
        return algorithm
    }


}