package com.illuminarean.miraoto.utils

object ComposeUtils {

    fun limitTextLength(text: String, maxLength: Int): String {
        return if (text.length > maxLength) {
            text.take(maxLength)
        } else {
            text
        }
    }
}