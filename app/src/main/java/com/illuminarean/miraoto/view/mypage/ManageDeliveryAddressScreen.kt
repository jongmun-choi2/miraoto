package com.illuminarean.miraoto.view.mypage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.model.DeliveryTextFieldState
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.addFocusCleaner
import com.illuminarean.miraoto.utils.Utils.removeSpace

@Composable
fun ManageDeliveryAddressScreen(
    userInfo: User,
    textFieldState: DeliveryTextFieldState,
    setUserData: (User.Delivery) -> Unit,
    onClickClose: () -> Unit,
    onClickEditUserInfo: () -> Unit
    ) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier = Modifier.fillMaxSize().imePadding()
    ) {
        Column(
            modifier = Modifier
                .background(Color.white)
                .safeContentPadding()
                .addFocusCleaner(focusManager)
        ) {
            CustomHeader(
                headerTitle = R.string.manage_delivery_address,
                headerIconType = HeaderIconType.ARROW,
                onClick = onClickClose,
                focusManager = focusManager
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        modifier = Modifier,
                        value = userInfo.delivery.receiverName ?: "",
                        headerTitle = R.string.recipient_name,
                        placeHolder = R.string.recipient_name_content,
                        state = if (textFieldState.receiverName == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.receiverName,
                        maxLength = 30,
                        onChangeText = { newValue ->
                            val newName = newValue.removeSpace()
                            setUserData(userInfo.delivery.copy(receiverName = newName))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = userInfo.delivery.receiverPhone ?: "",
                        headerTitle = R.string.recipient_phone,
                        placeHolder = R.string.recipient_phone_content,
                        state = if (textFieldState.receiverPhone == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.receiverPhone,
                        errorMessage = R.string.incorrect_phone_number,
                        maxLength = 11,
                        keyboardType = KeyboardType.Phone,
                        onChangeText = { newValue ->
                            setUserData(userInfo.delivery.copy(receiverPhone = newValue))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = userInfo.delivery.postalCode ?: "",
                        headerTitle = R.string.address,
                        placeHolder = R.string.post_code_7,
                        errorMessage = R.string.wrong_post_code,
                        state = if (textFieldState.postalCode == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.postalCode,
                        maxLength = 7,
                        keyboardType = KeyboardType.Number,
                        onChangeText = { newValue ->
                            setUserData(userInfo.delivery.copy(postalCode = newValue))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    Row {
                        Box(modifier = Modifier.weight(1f)) {
                            CustomOutlinedTextField(
                                value = userInfo.delivery.province ?: "",
                                placeHolder = R.string.province,
                                state = if (textFieldState.province == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.province,
                                maxLength = 30,
                                onChangeText = { newValue ->
                                    setUserData(userInfo.delivery.copy(province = newValue))
                                }
                            )
                        }
                        Spacer(modifier = Modifier.padding(start = 9.dp))
                        Box(modifier = Modifier.weight(1f)) {
                            CustomOutlinedTextField(
                                value = userInfo.delivery.city ?: "",
                                placeHolder = R.string.city,
                                state = if (textFieldState.city == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.city,
                                maxLength = 30,
                                onChangeText = { newValue ->
                                    setUserData(userInfo.delivery.copy(city = newValue))
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    CustomOutlinedTextField(
                        value = userInfo.delivery.address1 ?: "",
                        placeHolder = R.string.municipality_or_lower,
                        state = if (textFieldState.address1 == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.address1,
                        maxLength = 30,
                        onChangeText = { newValue ->
                            setUserData(userInfo.delivery.copy(address1 = newValue))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    CustomOutlinedTextField(
                        value = userInfo.delivery.address2 ?: "",
                        placeHolder = R.string.address_detail,
                        state = if (textFieldState.address2 == TextFieldState.CONFIRM) TextFieldState.ACTIVE else textFieldState.address2,
                        maxLength = 30,
                        onChangeText = { newValue ->
                            setUserData(userInfo.delivery.copy(address2 = newValue))
                        }
                    )
                }
                Spacer(modifier = Modifier.padding(top = 8.dp))
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 38.dp),
                    onClick = onClickEditUserInfo,
                    enabled = textFieldState.receiverName == TextFieldState.CONFIRM && textFieldState.receiverPhone == TextFieldState.CONFIRM && textFieldState.postalCode == TextFieldState.CONFIRM && textFieldState.province == TextFieldState.CONFIRM && textFieldState.city == TextFieldState.CONFIRM && textFieldState.address1 == TextFieldState.CONFIRM,
                    text = R.string.save,
                    textSize = 14,
                    focusManager = focusManager
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewManageDeliveryAddressScreen() {
    ManageDeliveryAddressScreen(
        userInfo = User(),
        textFieldState = DeliveryTextFieldState(),
        setUserData = {},
        onClickClose = {},
        onClickEditUserInfo = {}
    )
}