package com.illuminarean.miraoto.customCompose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.limitTextLength

@Composable
fun CustomText(
    value: String,
    textSize: Int,
    modifier: Modifier = Modifier,
    textColor: androidx.compose.ui.graphics.Color = Color.grey_900,
    textAlign: TextAlign = TextAlign.Start,
    isBold: Boolean = false,
    enable: Boolean = false,
    isUnderline: Boolean = false,
    onClick: () -> Unit = {}
) {
    Text(
        text = value,
        modifier = modifier
            .heightIn(min = 0.dp)
            .clickable(enable) { onClick() },
        textAlign = textAlign,
        textDecoration = if (isUnderline) TextDecoration.Underline else TextDecoration.None,
        color = textColor,
        fontSize = textSize.sp,
        fontFamily = notoSansJpFont,
        fontWeight = if (isBold) FontWeight.W700 else FontWeight.W400
    )
}

@Composable
fun CustomBackgroundText(
    value: String,
    modifier: Modifier = Modifier,
    textSize: Int = 14,
    textColor: androidx.compose.ui.graphics.Color = Color.grey_700,
    backgroundColor: androidx.compose.ui.graphics.Color = Color.text_background,
    isBold: Boolean = false,
    enable: Boolean = false,
    onClick: () -> Unit = {}
) {
    Text(
        text = value,
        textAlign = TextAlign.Center,
        modifier = modifier
            .heightIn(min = 0.dp)
            .clickable(enable) { onClick() }
            .background(backgroundColor, RoundedCornerShape(8))
            .padding(vertical = 14.dp)
            .fillMaxWidth(),
        color = textColor,
        fontSize = textSize.sp,
        fontFamily = notoSansJpFont,
        fontWeight = if (isBold) FontWeight.W700 else FontWeight.W400
    )
}

@Composable
fun CustomOutlinedTextField(
    value: String,
    placeHolder: String,
    state: TextFieldState,
    modifier: Modifier = Modifier,
    onChangeText: (String) -> Unit = {},
    maxLength: Int? = null,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    if (state == TextFieldState.READONLY) ReadOnlyOutlinedTextField(placeHolder) else {
        StandardOutlinedTextField(
            modifier = modifier,
            onChangeText = onChangeText,
            placeholderText = placeHolder,
            value = value,
            outlineColor = when (state) {
                TextFieldState.ACTIVE -> Color.grey_900
                TextFieldState.CONFIRM -> Color.green_500
                else -> Color.grey_900
            },
            isError = state == TextFieldState.ERROR,
            maxLength = maxLength,
            keyboardType = keyboardType
        )
    }
}

@Composable
fun StandardOutlinedTextField(
    value: String,
    placeholderText: String,
    onChangeText: (String) -> Unit,
    keyboardType: KeyboardType,
    modifier: Modifier = Modifier,
    outlineColor: androidx.compose.ui.graphics.Color = Color.grey_900,
    enable: Boolean = true,
    isError: Boolean = false,
    maxLength: Int? = null
) {
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = value,
        onValueChange = { newValue ->
            onChangeText(
                if (maxLength != null) limitTextLength(newValue, maxLength) else newValue
            )
        },
        textStyle = TextStyle(color = Color.grey_700),
        placeholder = {
            Text(
                text = placeholderText,
                fontSize = 14.sp
            )
        },
        enabled = enable,
        isError = isError,
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = androidx.compose.ui.graphics.Color.White,
            focusedIndicatorColor = outlineColor,
            focusedPlaceholderColor = Color.grey_100,
            unfocusedContainerColor = androidx.compose.ui.graphics.Color.White,
            unfocusedIndicatorColor = Color.grey_100,
            unfocusedPlaceholderColor = Color.grey_100,
            errorContainerColor = androidx.compose.ui.graphics.Color.White,
            errorIndicatorColor = Color.red_500
        ),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = keyboardType),
        visualTransformation = if (keyboardType == KeyboardType.Password) PasswordVisualTransformation() else VisualTransformation.None
    )
}

@Composable
fun ReadOnlyOutlinedTextField(value: String) {
    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = value,
        onValueChange = {},
        enabled = false,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.grey_100
        )
    )
}

@Preview
@Composable
fun PreviewTextField() {
    CustomBackgroundText(
        value = ""
    )
}

val notoSansJpFont = FontFamily(
    Font(R.font.notosansjp_400, FontWeight.W400),
    Font(R.font.notosansjp_700, FontWeight.W700)
)

enum class TextFieldState {
    READONLY, ACTIVE, ERROR, CONFIRM
}