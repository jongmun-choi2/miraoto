package com.illuminarean.miraoto.view.mypage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomAlertDialog
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedButton
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.customCompose.notoSansJpFont
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.addFocusCleaner
import com.illuminarean.miraoto.utils.Utils.currentDate
import com.illuminarean.miraoto.utils.Utils.removeSpace
import com.illuminarean.miraoto.view.login.setDatePickerDay
import com.illuminarean.miraoto.view.login.setDatePickerMonth
import com.ozcanalasalvar.wheelview.WheelView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPersonalInfoScreen(
    userInfo: User,
    userInfoTextFieldState: Triple<TextFieldState, TextFieldState, TextFieldState>,
    onClickClose: () -> Unit,
    setUserData: (User) -> Unit,
    onClickEditUserInfo: () -> Unit
    ) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    var showDatePicker by remember { mutableStateOf(false) }
    val userDateOfBirth = if(userInfo.dateOfBirth.isNullOrEmpty()) currentDate("yyyy-MM-dd").split("-") else userInfo.dateOfBirth.split("-")
    var selectedDate by remember {
        mutableStateOf(
            Triple(
                "${currentDate("yyyy").toInt()}",
                "${currentDate("MM").toInt()}",
                "${currentDate("dd").toInt()}"
            )
        )
    }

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
                headerTitle = R.string.user_info,
                headerIconType = HeaderIconType.ARROW,
                onClick = onClickClose,
                focusManager = focusManager
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxHeight()
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = userInfo.email,
                        headerTitle = R.string.email_address,
                        state = TextFieldState.READONLY
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = userInfo.name,
                        headerTitle = R.string.name,
                        placeHolder = R.string.name_content,
                        state = if (userInfoTextFieldState.first != TextFieldState.ERROR) TextFieldState.ACTIVE else TextFieldState.ERROR,
                        hint = "${userInfo.name.length}/12",
                        errorMessage = R.string.less_than_2_characters,
                        maxLength = 12,
                        onChangeText = { newValue ->
                            val newName = newValue.removeSpace() ?: ""
                            setUserData(userInfo.copy(name = newName))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    Column {
                        CustomText(
                            value = R.string.dateOfBirth,
                            textSize = 14,
                            textColor = Color.grey_400
                        )
                        Spacer(modifier = Modifier.padding(top = 4.dp))
                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .clickable {
                                    selectedDate = Triple(userDateOfBirth[0], userDateOfBirth[1], userDateOfBirth[2])
                                    focusManager.clearFocus()
                                    showDatePicker = true
                                },
                            value = userInfo.dateOfBirth ?: "",
                            onValueChange = {},
                            textStyle = TextStyle(color = Color.grey_700),
                            placeholder = {
                                Text(
                                    modifier = Modifier.offset(y = (-3).dp),
                                    text = stringResource(id = R.string.dateOfBirth_content),
                                    fontSize = 14.sp,
                                    fontFamily = notoSansJpFont,
                                    fontWeight = FontWeight.W400,
                                    overflow = TextOverflow.Visible,
                                    color = Color.grey_100
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = TextFieldDefaults.colors(
                                disabledContainerColor = Color.white,
                                disabledIndicatorColor = Color.grey_100,
                                disabledPlaceholderColor = Color.grey_100
                            ),
                            enabled = false
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    CustomOutlinedTextField(
                        value = userInfo.phone ?: "",
                        headerTitle = R.string.phone_number,
                        placeHolder = R.string.phone_number_content,
                        state = if (userInfoTextFieldState.third != TextFieldState.ERROR) TextFieldState.ACTIVE else TextFieldState.ERROR,
                        keyboardType = KeyboardType.Phone,
                        errorMessage = R.string.incorrect_phone_number,
                        maxLength = 11,
                        onChangeText = { newValue ->
                            setUserData(userInfo.copy(phone = newValue))
                        }
                    )
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    Column {
                        CustomText(
                            value = R.string.gender,
                            textSize = 14,
                            textColor = Color.grey_400
                        )
                        Spacer(modifier = Modifier.padding(top = 4.dp))
                        Row {
                            CustomOutlinedButton(
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    setUserData(userInfo.copy(gender = if (userInfo.gender == "MALE") null else "MALE"))
                                },
                                text = R.string.male,
                                isClicked = userInfo.gender == "MALE",
                                focusManager = focusManager
                            )
                            Spacer(modifier = Modifier.padding(start = 9.dp))
                            CustomOutlinedButton(
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    setUserData(userInfo.copy(gender = if (userInfo.gender == "FEMALE") null else "FEMALE"))
                                },
                                text = R.string.female,
                                isClicked = userInfo.gender == "FEMALE",
                                focusManager = focusManager
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.padding(top = 8.dp))
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 38.dp),
                    onClick = onClickEditUserInfo,
                    enabled = userInfoTextFieldState.first == TextFieldState.CONFIRM && userInfoTextFieldState.second == TextFieldState.CONFIRM && userInfoTextFieldState.third != TextFieldState.ERROR,
                    text = R.string.save,
                    textSize = 14,
                    focusManager = focusManager
                )
            }
        }
            if (userInfoTextFieldState.second == TextFieldState.ERROR) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.grey_900_alpha_40)
                        .clickable(enabled = false) {}
                ) {
                    CustomAlertDialog(
                        modifier = Modifier.align(androidx.compose.ui.Alignment.Center),
                        value = R.string.not_enable_under_14_years_old,
                        buttonString = arrayListOf(
                            R.string.confirm
                        ),
                        onClickButton = arrayListOf(
                            { setUserData(userInfo.copy(dateOfBirth = null)) }
                        )
                    )
                }
            }

        if (showDatePicker) {
            val list1 = mutableListOf<String>()
            for (value in 1900..currentDate("yyyy").toInt()) {
                list1.add("$value")
            }

            val list2 = mutableListOf<String>()
            for (value in 1..12) {
                list2.add("$value")
            }

            val list3 = mutableListOf<String>()
            for (value in 1..31) {
                list3.add("$value")
            }

            ModalBottomSheet(
                modifier = Modifier.safeContentPadding(),
                onDismissRequest = { showDatePicker = false },
                sheetState = rememberModalBottomSheetState(
                    skipPartiallyExpanded = true
                ),
                containerColor = Color.white,
                dragHandle = null,
                shape = RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp)
            ) {
                Column(
                    modifier = Modifier
                        .background(Color.white)
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(modifier = Modifier.size(24.dp), onClick = {
                            showDatePicker = false
                        }) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_close),
                                contentDescription = null
                            )
                        }
                        CustomText(
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clickable {
                                    if (selectedDate.second.length == 1) selectedDate = Triple(selectedDate.first, "0${selectedDate.second}", selectedDate.third)
                                    setUserData(userInfo.copy(dateOfBirth = "${selectedDate.first}-${selectedDate.second}-${selectedDate.third}"))
                                    showDatePicker = false
                                },
                            value = R.string.confirm,
                            textSize = 16,
                            isBold = true
                        )
                    }
                    Row {
                        Box(modifier = Modifier.weight(1f)) {
                            WheelView(modifier = Modifier,
                                itemSize = DpSize(150.dp, 40.dp),
                                selection = if (userInfo.dateOfBirth.isNullOrEmpty()) list1.size - 1 else userDateOfBirth[0].toInt() - 1900,
                                isEndless = false,
                                itemCount = list1.size,
                                rowOffset = 2,
                                onFocusItem = {
                                    selectedDate = Triple(
                                        (it + 1900).toString(),
                                        selectedDate.second,
                                        selectedDate.third
                                    )
                                },
                                content = {
                                    Text(
                                        text = list1[it],
                                        textAlign = TextAlign.Start,
                                        fontSize = 17.sp,
                                        color = Color.grey_900
                                    )
                                })
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(modifier = Modifier.weight(1f)) {
                            WheelView(modifier = Modifier,
                                itemSize = DpSize(150.dp, 40.dp),
                                selection = if (userInfo.dateOfBirth.isNullOrEmpty()) currentDate("MM").toInt() - 1 else userDateOfBirth[1].toInt() -1,
                                isEndless = false,
                                itemCount = setDatePickerMonth(selectedDate.first),
                                rowOffset = 2,
                                onFocusItem = {
                                    selectedDate = Triple(
                                        selectedDate.first,
                                        (it + 1).toString(),
                                        selectedDate.third
                                    )
                                },
                                content = {
                                    Text(
                                        text = list2[it],
                                        textAlign = TextAlign.Start,
                                        fontSize = 17.sp,
                                        color = Color.grey_900
                                    )
                                })
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(modifier = Modifier.weight(1f)) {
                            WheelView(modifier = Modifier,
                                itemSize = DpSize(150.dp, 40.dp),
                                selection = if (userInfo.dateOfBirth.isNullOrEmpty()) currentDate("dd").toInt() - 1 else userDateOfBirth[2].toInt() - 1,
                                isEndless = false,
                                itemCount = setDatePickerDay(
                                    selectedDate.first,
                                    selectedDate.second
                                ),
                                rowOffset = 2,
                                onFocusItem = {
                                    selectedDate = Triple(
                                        selectedDate.first,
                                        selectedDate.second,
                                        if(it < 10) "0${it + 1}" else (it + 1).toString()
                                    )
                                },
                                content = {
                                    Text(
                                        text = list3[it],
                                        textAlign = TextAlign.Start,
                                        fontSize = 17.sp,
                                        color = Color.grey_900
                                    )
                                })
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewEditPersonalInfoScreen() {
    EditPersonalInfoScreen(userInfo = User(),
        userInfoTextFieldState = Triple(TextFieldState.ACTIVE, TextFieldState.ACTIVE, TextFieldState.ACTIVE),
        onClickClose = {},
        setUserData = {},
        onClickEditUserInfo = {}
    )
}