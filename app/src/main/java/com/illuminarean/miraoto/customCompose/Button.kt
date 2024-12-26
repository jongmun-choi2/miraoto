package com.illuminarean.miraoto.customCompose

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.illuminarean.miraoto.ui.theme.Color

// 버튼 클릭 시 다른 TextField 등의 포커싱을 없애고 싶을 경우 focusManager 선언
@Composable
fun CustomFilledButton(
    onClick: () -> Unit,
    enabled: Boolean,
    @StringRes text: Int,
    textSize: Int,
    modifier: Modifier = Modifier,
    isBold: Boolean = true,
    focusManager: FocusManager? = null
) {
    Button(
        onClick = {
            focusManager?.clearFocus()
            onClick()
                  },
        enabled = enabled,
        modifier = modifier.defaultMinSize(1.dp, 1.dp),
        contentPadding = PaddingValues(0.dp, 0.dp, 0.dp, 0.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.grey_900,
            disabledContainerColor = Color.grey_100
        )
    ) {
        Text(
            text = stringResource(id = text),
            modifier = Modifier.padding(0.dp, 12.dp, 0.dp, 14.dp),
            color = Color.white,
            fontSize = textSize.sp,
            fontFamily = notoSansJpFont,
            fontWeight = if (isBold) FontWeight.W700 else FontWeight.W400
        )
    }
}

// 추후 수정 요함. 수정 후 해당 주석 제거 예정
@Composable
fun CustomOutlinedButton(
    onClick: () -> Unit,
    enabled: Boolean,
    text: String,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = { onClick() },
        modifier = modifier,
        enabled = enabled
    ) {
        Text(text = text)
    }
}

@Preview
@Composable
fun PreviewButton() {}