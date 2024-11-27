package com.illuminarean.miraoto.customCompose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.ui.theme.Color

@Composable
fun CustomDialog(
    value: String,
    modifier: Modifier = Modifier,
    buttonString: ArrayList<String>? = null,
    onClickButton: ArrayList<() -> Unit>? = null
) {
    val numberOfButton = buttonString?.size?.minus(1)
    Box(
        modifier = modifier
            .fillMaxWidth(0.8F)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.alert_background)
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center)
        ) {
            CustomText(
                modifier = Modifier
                    .padding(top = 19.dp, start = 16.dp, end = 16.dp)
                    .align(Alignment.CenterHorizontally),
                value = value,
                textSize = 13,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.padding(top = 15.dp))
            HorizontalDivider(thickness = 0.3.dp, color = Color.divider_color)
            Row(
                modifier = Modifier.height(44.dp)
            ) {
                for (i in 0..numberOfButton!!) {
                    Button(
                        modifier = Modifier.weight(numberOfButton + 1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.transparent,
                            disabledContainerColor = Color.transparent
                        ),
                        onClick = { onClickButton?.get(i)?.invoke() }) {
                        Text(text = buttonString[i], color = Color.alert_button_color)
                    }
                    if (i != numberOfButton) {
                        VerticalDivider(thickness = 0.3.dp, color = Color.divider_color)
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewCustomDialog() {
    CustomDialog("", buttonString = arrayListOf("1", "2", "3"))
}