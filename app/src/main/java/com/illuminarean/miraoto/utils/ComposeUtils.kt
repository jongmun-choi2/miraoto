package com.illuminarean.miraoto.utils

object ComposeUtils {

    // compose의 경우 최대 글자 제한이 없어 로직 구성
    fun limitTextLength(text: String, maxLength: Int): String {
        return if (text.length > maxLength) {
            text.take(maxLength)
        } else {
            text
        }
    }
}