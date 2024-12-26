package com.illuminarean.miraoto.utils

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.input.pointer.pointerInput

object ComposeUtils {

    // compose의 경우 최대 글자 제한이 없어 로직 구성
    fun limitTextLength(text: String, maxLength: Int): String {
        return if (text.length > maxLength) {
            text.take(maxLength)
        } else {
            text
        }
    }

    // 키보드 외 영역 터치 시 포커싱 없애기
    fun Modifier.addFocusCleaner(focusManager: FocusManager): Modifier {
        return this.pointerInput(Unit) {
            detectTapGestures(onTap = {
                focusManager.clearFocus()
            })
        }
    }
}