package com.illuminarean.miraoto.customCompose

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.illuminarean.miraoto.R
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

@Composable
fun CustomOutlinedButton(
    onClick: () -> Unit,
    @StringRes text: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isClicked: Boolean = true,
    focusManager: FocusManager? = null
) {
    OutlinedButton(
        onClick = {
            onClick()
            focusManager?.clearFocus()
                  },
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(8.dp),
        enabled = enabled,
        border = BorderStroke(
            width = 1.dp,
            color = if (isClicked) Color.grey_900 else Color.grey_100
        )
    ) {
        CustomText(
            value = text,
            textSize = 14,
            textColor = if (isClicked) Color.grey_900 else Color.grey_100
        )
    }
}

@Preview
@Composable
fun PreviewButton() {}