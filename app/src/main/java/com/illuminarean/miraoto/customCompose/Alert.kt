package com.illuminarean.miraoto.customCompose

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.ui.theme.Color

@Composable
fun CustomAlertDialog(
    @StringRes value: Int,
    modifier: Modifier = Modifier,
    @StringRes title: Int? = null,
    buttonString: ArrayList<Int>? = null,
    onClickButton: ArrayList<() -> Unit>? = null
) {
    val numberOfButton = buttonString?.size?.minus(1)
    Box(
        modifier = modifier
            .fillMaxWidth(0.8F)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.white)
            .padding(top = 24.dp, start = 16.dp, bottom = 16.dp, end = 16.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center)
        ) {
            if (title != null) {
                CustomText(
                    modifier = Modifier
                        .padding(horizontal = 24.dp)
                        .align(Alignment.CenterHorizontally),
                    value = title,
                    isBold = true,
                    textSize = 16,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.padding(top = 8.dp))
            }
            CustomText(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .align(Alignment.CenterHorizontally),
                value = value,
                textSize = 13,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.padding(top = 24.dp))
            Row(
                modifier = Modifier.padding()
            ) {
                for (i in 0..numberOfButton!!) {
                    Button(
                        modifier = Modifier.weight(numberOfButton + 1f),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(0.dp, 0.dp, 0.dp, 0.dp),
                        colors = ButtonDefaults.buttonColors(
                            // 디자인이 최대 버튼이 2개까지만 설계되어있어 해당 디자인에 맞게 버튼 색상을 설계
                            containerColor = if (numberOfButton > 0 && i == 0) Color.grey_50 else Color.grey_900
                        ),
                        onClick = { onClickButton?.get(i)?.invoke() }) {
                        Text(text = stringResource(id = buttonString[i]), color = if (numberOfButton > 0 && i == 0) Color.grey_300 else Color.white_100)
                    }
                    if (i != numberOfButton) Spacer(modifier = Modifier.padding(end = 9.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewCustomDialog() {}