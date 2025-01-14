package com.illuminarean.miraoto.view.login

import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.CustomAlertDialog
import com.illuminarean.miraoto.customCompose.CustomCheckBox
import com.illuminarean.miraoto.customCompose.CustomFilledButton
import com.illuminarean.miraoto.customCompose.CustomHeader
import com.illuminarean.miraoto.customCompose.CustomOutlinedTextField
import com.illuminarean.miraoto.customCompose.CustomText
import com.illuminarean.miraoto.customCompose.HeaderIconType
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.customCompose.notoSansJpFont
import com.illuminarean.miraoto.ui.theme.Color
import com.illuminarean.miraoto.utils.ComposeUtils.addFocusCleaner
import com.illuminarean.miraoto.utils.Utils.currentDate
import com.illuminarean.miraoto.utils.Utils.removeSpace
import com.illuminarean.miraoto.viewmodel.ResetPasswordEvents
import com.ozcanalasalvar.wheelview.WheelView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetUserInfoScreen(
    name: String,
    dateOfBirth: String,
    userInfoState: Pair<TextFieldState, TextFieldState>,
    fullAgreement: Boolean,
    policeConsents: Triple<Boolean, Boolean, Boolean>,
    setName: (String) -> Unit,
    setDateOfBirth: (String?) -> Unit,
    onClickBackButton: (ResetPasswordEvents) -> Unit,
    onClickFullAgreement: () -> Unit,
    onClickPoliceConsent: (PoliceConsent) -> Unit,
    onClickBottomSheetAgree: (PoliceConsent) -> Unit,
    onClickSignUp: () -> Unit
) {

    val focusManager = LocalFocusManager.current
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember {
        mutableStateOf(Triple("${currentDate("yyyy").toInt()}", "${currentDate("MM").toInt()}", "${currentDate("dd").toInt()}"))
    }
    var showBottomSheet by remember { mutableStateOf(false) }
    var police by remember { mutableStateOf(PoliceConsent.SERVICE) }

    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.white)
                .safeContentPadding()
                .addFocusCleaner(focusManager)
        ) {
            CustomHeader(
                headerTitle = R.string.user_info,
                headerIconType = HeaderIconType.ARROW,
                onClick = { onClickBackButton(ResetPasswordEvents.ClickClose) },
                focusManager = focusManager
            )
            Column(
                modifier = Modifier
                    .padding(start = 20.dp, top = 24.dp, end = 20.dp, bottom = 38.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    CustomOutlinedTextField(
                        value = name,
                        headerTitle = R.string.name,
                        placeHolder = R.string.name_content,
                        state = userInfoState.first,
                        maxLength = 12,
                        hint = "${name.length}/12",
                        errorMessage = R.string.less_than_2_characters,
                        onChangeText = { newValue ->
                            val newName = newValue.removeSpace() ?: ""
                            setName(newName)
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
                                    focusManager.clearFocus()
                                    showDatePicker = true
                                },
                            value = if (userInfoState.second != TextFieldState.CONFIRM) "" else dateOfBirth,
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
                            colors = TextFieldDefaults.colors(
                                disabledContainerColor = Color.white,
                                disabledIndicatorColor = if (userInfoState.second == TextFieldState.CONFIRM) Color.green_500 else Color.grey_100,
                                disabledPlaceholderColor = Color.grey_100
                            ),
                            enabled = false,
                            shape = RoundedCornerShape(8.dp)
                        )
                        Spacer(modifier = Modifier.padding(top = 4.dp))
                        CustomText(
                            value = R.string.parental_consent,
                            textSize = 12,
                            textColor = Color.grey_100
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 32.dp))
                    Box(modifier = Modifier.clip(RoundedCornerShape(8.dp))) {
                        CustomCheckBox(
                            modifier = Modifier
                                .background(Color.grey_25)
                                .padding(start = 16.dp, top = 12.dp, bottom = 12.dp),
                            title = R.string.full_agreement,
                            textColor = Color.grey_300,
                            isBold = true,
                            checked = fullAgreement,
                            checkBoxClick = onClickFullAgreement,
                            focusManager = focusManager
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 16.dp))
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        CustomCheckBox(
                            title = R.string.service_policy,
                            checked = policeConsents.first,
                            checkBoxClick = {
                                onClickPoliceConsent(PoliceConsent.SERVICE)
                            },
                            arrowIcon = true,
                            arrowIconClick = {
                                police = PoliceConsent.SERVICE
                                showBottomSheet = true
                            },
                            focusManager = focusManager
                        )
                        Spacer(modifier = Modifier.padding(top = 16.dp))
                        CustomCheckBox(
                            title = R.string.privacy_policy,
                            checked = policeConsents.second,
                            checkBoxClick = {
                                onClickPoliceConsent(PoliceConsent.PRIVACY)
                            },
                            arrowIcon = true,
                            arrowIconClick = {
                                police = PoliceConsent.PRIVACY
                                showBottomSheet = true
                            },
                            focusManager = focusManager
                        )
                        Spacer(modifier = Modifier.padding(top = 16.dp))
                        CustomCheckBox(
                            title = R.string.marketing_policy,
                            checked = policeConsents.third,
                            checkBoxClick = {
                                onClickPoliceConsent(PoliceConsent.MARKETING)
                            },
                            arrowIcon = true,
                            arrowIconClick = {
                                police = PoliceConsent.MARKETING
                                showBottomSheet = true
                            },
                            focusManager = focusManager
                        )
                    }
                }
                CustomFilledButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onClickSignUp,
                    enabled = userInfoState.first == TextFieldState.CONFIRM && userInfoState.second == TextFieldState.CONFIRM && policeConsents.first && policeConsents.second,
                    text = R.string.signup_complete,
                    textSize = 14,
                    focusManager = focusManager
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
                                    setDateOfBirth("${selectedDate.first}${selectedDate.second}${selectedDate.third}")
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
                                selection = selectedDate.first.toInt() - 1900,
                                isEndless = false,
                                itemCount = list1.size,
                                rowOffset = 2,
                                onFocusItem = {
                                    selectedDate = Triple((it + 1900).toString(), selectedDate.second, selectedDate.third)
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
                                selection = selectedDate.second.toInt() - 1,
                                isEndless = false,
                                itemCount = setDatePickerMonth(selectedDate.first),
                                rowOffset = 2,
                                onFocusItem = {
                                    selectedDate = Triple(selectedDate.first, (it + 1).toString(), selectedDate.third)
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
                                selection = selectedDate.third.toInt() - 1,
                                isEndless = false,
                                itemCount = setDatePickerDay(selectedDate.first, selectedDate.second),
                                rowOffset = 2,
                                onFocusItem = {
                                    val selectedDay = it + 1
                                    selectedDate = Triple(selectedDate.first, selectedDate.second, if(selectedDay < 10) "0$selectedDay" else selectedDay.toString())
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

        if (userInfoState.second == TextFieldState.ERROR) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.grey_900_alpha_40)
                    .clickable(false) {}
            ) {
                CustomAlertDialog(
                    modifier = Modifier.align(Alignment.Center),
                    value = R.string.under_14_years_old,
                    buttonString = arrayListOf(R.string.confirm),
                    onClickButton = arrayListOf({
                        setDateOfBirth(null)
                    })
                )
            }
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            modifier = Modifier.safeContentPadding(),
            onDismissRequest = { showBottomSheet = false },
            sheetState = rememberModalBottomSheetState(
                skipPartiallyExpanded = true
            ),
            containerColor = Color.white,
            dragHandle = null,
            shape = RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 20.dp, bottom = 19.dp)
                ) {
                    IconButton(modifier = Modifier.size(24.dp), onClick = {
                        showBottomSheet = false
                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_close),
                            contentDescription = null
                        )
                    }
                    CustomText(
                        modifier = Modifier.align(Alignment.Center),
                        value = when (police) {
                            PoliceConsent.SERVICE -> R.string.service_policy
                            PoliceConsent.PRIVACY -> R.string.privacy_policy
                            else -> R.string.marketing_policy
                        },
                        textSize = 16,
                        isBold = true
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .padding(horizontal = 20.dp)
                        .background(Color.border)
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 20.dp,
                            top = 32.dp,
                            end = 20.dp,
                            bottom = 38.dp
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .weight(1f)
                    ) {
                        CustomText(
                            value = stringResource(id = R.string.police_content),
                            textSize = 14
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 34.dp))
                    CustomFilledButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            onClickBottomSheetAgree(police)
                            showBottomSheet = false
                        },
                        enabled = true,
                        text = R.string.agree,
                        textSize = 14
                    )
                }
            }
        }
    }

    BackHandler {
        onClickBackButton(ResetPasswordEvents.ClickClose)
    }
}

fun setDatePickerMonth(year: String): Int {
    return when {
        year == currentDate("yyyy") -> currentDate("MM").toInt()
        else -> 12
    }
}
fun setDatePickerDay(year: String, month: String): Int {
    val oddMonth = listOf(1,3,5,7,8,10,12)
    val selectedMonth = if (month.length == 1) "0$month" else month
    return when {
        year == currentDate("yyyy") && selectedMonth == currentDate("MM") -> currentDate("dd").toInt()
        oddMonth.contains(month.toInt()) -> 31
        else -> 30
    }
}

enum class PoliceConsent {
    SERVICE, PRIVACY, MARKETING
}

@Preview
@Composable
fun PreviewSetUserInfoScreen() {
    SetUserInfoScreen("", "", Pair(TextFieldState.ACTIVE, TextFieldState.ACTIVE), false, Triple(false, false, false), {}, {}, {}, {}, {}, {}, {})
}