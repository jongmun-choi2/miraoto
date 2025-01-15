package com.illuminarean.miraoto.view.gacha

import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.annotation.OptIn
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.view.postOnAnimationDelayed
import androidx.databinding.DataBindingUtil
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Metadata
import androidx.media3.common.Player
import androidx.media3.common.Timeline
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.ActivityGachaBinding
import com.illuminarean.miraoto.utils.Utils.setStatusBar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class GachaActivity : AppCompatActivity(), RequestListener<Drawable> {

    private lateinit var binding : ActivityGachaBinding
    private lateinit var player: ExoPlayer
    private lateinit var mediaPlayer: MediaPlayer
    private var animationStartOffset = 0L
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_gacha)
        binding.lifecycleOwner = this
        mediaPlayer = MediaPlayer.create(this@GachaActivity, R.raw.miraoto_gacha_sound)

        setStatusBar(binding.root, false)

        initPlayer()



    }

    @OptIn(UnstableApi::class)
    private fun initPlayer() {
        player = ExoPlayer.Builder(this).build()
        binding.playerView.player = player
        val mediaItem = MediaItem.fromUri("android.resource://" +  packageName+ "/" + R.raw.miraoto_gacha_motion_s)
        player.addMediaItem(mediaItem)
        player.addMediaItem(MediaItem.fromUri("android.resource://" + packageName + "/" + R.raw.miraoto_gacha_bg_ef))
        player.repeatMode = ExoPlayer.REPEAT_MODE_OFF
        player.prepare()
        player.volume = 1.0f
        player.play()

        Glide.with(this).load("https://imgnews.pstatic.net/image/139/2025/01/14/0002216990_008_20250114152215007.jpg?type=w647").into(binding.ivThumbNail)
        val animation = AnimationUtils.loadAnimation(this, R.anim.card_scale)
        animation.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {
                if(animation != null) {
                    mediaPlayer.start()

                }
            }

            override fun onAnimationEnd(animation: Animation?) {}

            override fun onAnimationRepeat(animation: Animation?) {}
        })

        player.addListener(object: Player.Listener {

            override fun onEvents(player: Player, events: Player.Events) {
                super.onEvents(player, events)

                if(player.duration >0 && animationStartOffset == 0L){
                    animationStartOffset = player.duration + 500
                    binding.ivThumbNail.postOnAnimationDelayed(animationStartOffset, {
                        binding.ivThumbNail.visibility = View.VISIBLE
                        binding.ivThumbNail.clearAnimation()
                        binding.ivThumbNail.startAnimation(animation)
                        binding.cardBackground.visibility = View.VISIBLE
                        binding.cardBackground.clearAnimation()
                        binding.cardBackground.startAnimation(AnimationUtils.loadAnimation(this@GachaActivity, R.anim.card_bg_alpha))
                    })
                }
            }

            override fun onPositionDiscontinuity(
                oldPosition: Player.PositionInfo,
                newPosition: Player.PositionInfo,
                reason: Int
            ) {
                super.onPositionDiscontinuity(oldPosition, newPosition, reason)
                if(newPosition.mediaItemIndex==1 && player.repeatMode == ExoPlayer.REPEAT_MODE_OFF) {

                    player.repeatMode = ExoPlayer.REPEAT_MODE_ONE
                }
            }


        })
    }

    override fun onLoadFailed(
        e: GlideException?,
        model: Any?,
        target: Target<Drawable>,
        isFirstResource: Boolean
    ): Boolean {
        return false
    }

    override fun onResourceReady(
        resource: Drawable,
        model: Any,
        target: Target<Drawable>?,
        dataSource: DataSource,
        isFirstResource: Boolean
    ): Boolean {

        binding.ivThumbNail.setImageDrawable(resource)
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
        mediaPlayer.release()
    }
}