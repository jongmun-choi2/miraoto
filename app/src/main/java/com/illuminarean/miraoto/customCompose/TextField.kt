package com.illuminarean.miraoto.customCompose

import androidx.annotation.StringRes
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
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
    isUnderline: Boolean = false,
) {
    Text(
        modifier = modifier.heightIn(min = 0.dp),
        text = value,
        textAlign = textAlign,
        textDecoration = if (isUnderline) TextDecoration.Underline else TextDecoration.None,
        color = textColor,
        lineHeight = 25.6.sp,
        fontSize = textSize.sp,
        fontFamily = notoSansJpFont,
        fontWeight = if (isBold) FontWeight.W700 else FontWeight.W400
    )
}

@Composable
fun CustomText(
    @StringRes value: Int,
    textSize: Int,
    modifier: Modifier = Modifier,
    textColor: androidx.compose.ui.graphics.Color = Color.grey_900,
    textAlign: TextAlign = TextAlign.Start,
    isBold: Boolean = false,
    isUnderline: Boolean = false
) {
    Text(
        modifier = modifier.heightIn(min = 0.dp),
        text = stringResource(id = value),
        textAlign = textAlign,
        textDecoration = if (isUnderline) TextDecoration.Underline else TextDecoration.None,
        color = textColor,
        lineHeight = 25.6.sp,
        fontSize = textSize.sp,
        fontFamily = notoSansJpFont,
        fontWeight = if (isBold) FontWeight.W700 else FontWeight.W400
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomOutlinedTextField(
    value: String,
    state: TextFieldState,
    modifier: Modifier = Modifier,
    onChangeText: (String) -> Unit = {},
    @StringRes placeHolder: Int? = null,
    maxLength: Int? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    @StringRes headerTitle: Int? = null,
    @StringRes errorMessage: Int? = null,
    hint: String? = null
) {
    val enabled = state != TextFieldState.READONLY
    val interactionSource = remember { MutableInteractionSource() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    Column {
        if (headerTitle != null) {
            CustomText(value = headerTitle, textSize = 14, textColor = Color.grey_400)
            Spacer(modifier = Modifier.padding(top = 4.dp))
        }
        Box {
            BasicTextField(
                modifier = modifier.fillMaxWidth().height(48.dp),
                value = value,
                textStyle = TextStyle(color = if (state == TextFieldState.READONLY) Color.grey_200 else Color.grey_700),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = keyboardType,
                    imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions( onDone = {
                    keyboardController?.hide()
                    focusManager.clearFocus()
                }),
                visualTransformation = if (keyboardType == KeyboardType.Password) PasswordVisualTransformation() else VisualTransformation.None,
                onValueChange = { newValue ->
                    onChangeText(
                        if (maxLength != null) limitTextLength(newValue, maxLength) else newValue
                    )
                },
                interactionSource = interactionSource
            ) {
                OutlinedTextFieldDefaults.DecorationBox(
                    value = value,
                    innerTextField = it,
                    enabled = enabled,
                    singleLine = true,
                    visualTransformation = VisualTransformation.None,
                    interactionSource = interactionSource,
                    placeholder = {
                        if (placeHolder != null) {
                            Text(
                                modifier = Modifier.offset(y = (-1).dp),
                                text = stringResource(id = placeHolder),
                                fontSize = 14.sp,
                                fontFamily = notoSansJpFont,
                                fontWeight = FontWeight.W400,
                                overflow = TextOverflow.Visible,
                                color = Color.grey_100,
                                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                            )
                        }
                    },
                    container = {
                        OutlinedTextFieldDefaults.Container(
                            enabled = state != TextFieldState.READONLY,
                            isError = state == TextFieldState.ERROR,
                            interactionSource = interactionSource,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.white,
                                focusedIndicatorColor = when (state) {
                                    TextFieldState.ACTIVE -> Color.grey_900
                                    TextFieldState.CONFIRM -> Color.green_500
                                    else -> Color.grey_900
                                },
                                focusedPlaceholderColor = Color.grey_100,
                                unfocusedContainerColor = Color.white,
                                unfocusedIndicatorColor = when (state) {
                                    TextFieldState.CONFIRM -> Color.green_500
                                    else -> Color.grey_100
                                },
                                unfocusedPlaceholderColor = Color.grey_100,
                                errorContainerColor = Color.white,
                                errorIndicatorColor = Color.red_500,
                                disabledContainerColor = Color.grey_50,
                                disabledIndicatorColor = Color.grey_100
                            ),
                            shape = RoundedCornerShape(8.dp),
                            focusedBorderThickness = 1.5.dp,
                            unfocusedBorderThickness = 1.dp
                        )
                    }
                )
            }
            if (hint != null) {
                Row(
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 15.dp)
                ) {
                    CustomText(value = hint, textSize = 13, textColor = Color.grey_100)
                }
            }
        }
        if (errorMessage != null && state == TextFieldState.ERROR) {
            Spacer(modifier = Modifier.padding(top = 4.dp))
            CustomText(value = errorMessage, textSize = 12, textColor = Color.red_500)
        }
    }
}

@Preview
@Composable
fun PreviewTextField() {
    CustomOutlinedTextField("", TextFieldState.ACTIVE)
}

val notoSansJpFont = FontFamily(
    Font(R.font.notosansjp_400, FontWeight.W400),
    Font(R.font.notosansjp_700, FontWeight.W700)
)

enum class TextFieldState {
    READONLY, ACTIVE, ERROR, CONFIRM
}