package com.illuminarean.miraoto.entries

import com.illuminarean.miraoto.R

enum class ProjectState(s: String) {
    ACTIVE("ACTIVE") {
        override fun getTextResource(): Int {
            return R.string.project_ing
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_green_500
        }
    },
    UPCOMING("UPCOMING") {
        override fun getTextResource(): Int {
            return R.string.project_wait
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_yellow_500
        }
    },
    FUNDED("FUNDED") {
        override fun getTextResource(): Int {
            return R.string.project_success
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_grey_200
        }
    },
    CLOSED("CLOSED") {
        override fun getTextResource(): Int {
            return R.string.project_end
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_grey_200
        }
    };

    abstract fun getTextResource() : Int
    abstract fun getBackgroundResource() : Int
}