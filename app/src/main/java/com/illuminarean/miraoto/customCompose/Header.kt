package com.illuminarean.miraoto.customCompose

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.ui.theme.Color

// 버튼 클릭 시 다른 TextField 등의 포커싱을 없애고 싶을 경우 focusManager 선언
@Composable
fun CustomHeader(
    @StringRes headerTitle: Int?,
    headerIconType: HeaderIconType = HeaderIconType.NOT_THING,
    onClick: () -> Unit = {},
    focusManager: FocusManager? = null
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 11.dp, bottom = 11.dp)
    ) {
        if (headerIconType != HeaderIconType.NOT_THING) {
            IconButton(
                onClick = {
                    focusManager?.clearFocus()
                    onClick()
                          },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    painter = if (headerIconType == HeaderIconType.CLOSE) painterResource(id = R.drawable.ic_close) else painterResource(
                        id = R.drawable.ic_arrow_left
                    ),
                    contentDescription = null
                )
            }
        }
        Text(
            modifier = Modifier
                .align(Alignment.Center),
            text = headerTitle?.let { stringResource(id = it) } ?: "",
            textAlign = TextAlign.Center,
            fontFamily = notoSansJpFont,
            fontWeight = FontWeight.W700,
            fontSize = 16.sp,
            color = Color.grey_700
        )
    }
}

@Preview
@Composable
fun PreviewHeader() {
    CustomHeader(headerTitle = null)
}

enum class HeaderIconType {
    NOT_THING, CLOSE, ARROW
}