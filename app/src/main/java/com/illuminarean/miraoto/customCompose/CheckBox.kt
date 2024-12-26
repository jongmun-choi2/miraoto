package com.illuminarean.miraoto.customCompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.ui.theme.Color

// 버튼 클릭 시 다른 TextField 등의 포커싱을 없애고 싶을 경우 focusManager 선언
@Composable
fun CustomCheckBox(
    title: Int,
    checkBoxClick: () -> Unit,
    modifier: Modifier = Modifier,
    textColor: androidx.compose.ui.graphics.Color = Color.grey_500,
    textSize: Int = 16,
    isBold: Boolean = false,
    checked: Boolean = false,
    arrowIcon: Boolean = false,
    arrowIconClick: () -> Unit = {},
    focusManager: FocusManager? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    focusManager?.clearFocus()
                    checkBoxClick()
                          },
                modifier = Modifier.size(24.dp)
            ) {
                Image(
                    painter = if (checked) painterResource(id = R.drawable.ic_checked) else painterResource(
                        id = R.drawable.ic_unchecked
                    ),
                    contentDescription = "checkIcon"
                )
            }
           Spacer(modifier = Modifier.padding(start = 8.dp))
           CustomText(value = stringResource(id = title), textSize = textSize, textColor = textColor, isBold = isBold)
       }
        if (arrowIcon) Icon(
            modifier = Modifier.clickable{
                focusManager?.clearFocus()
                arrowIconClick()
                                         },
            painter = painterResource(id = R.drawable.ic_angle_right),
            contentDescription = "goToDetailPage",)
    }
}


@Preview
@Composable
fun PreviewCustomCheckBox() {
    Box(modifier = Modifier.background(Color.white)) {
        CustomCheckBox(R.string.full_agreement, checkBoxClick = {}, arrowIcon = true)
    }
}