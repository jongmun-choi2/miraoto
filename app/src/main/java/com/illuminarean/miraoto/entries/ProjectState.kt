package com.illuminarean.miraoto.entries

import com.illuminarean.miraoto.R

enum class ProjectState {
    ING {
        override fun getTextResource(): Int {
            return R.string.project_ing
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_green_500
        }
    },
    WAITING {
        override fun getTextResource(): Int {
            return R.string.project_wait
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_yellow_500
        }
    },
    SUCCESS {
        override fun getTextResource(): Int {
            return R.string.project_success
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_grey_100
        }
    },
    END {
        override fun getTextResource(): Int {
            return R.string.project_end
        }

        override fun getBackgroundResource(): Int {
            return R.drawable.bg_stroke_radius_200_grey_100
        }
    };

    abstract fun getTextResource() : Int
    abstract fun getBackgroundResource() : Int
}