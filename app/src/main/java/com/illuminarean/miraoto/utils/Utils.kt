package com.illuminarean.miraoto.utils

import android.content.Context
import android.util.Patterns
import android.view.Gravity
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import android.view.Window
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.databinding.DataBindingUtil
import com.google.android.material.snackbar.Snackbar
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.customCompose.TextFieldState
import com.illuminarean.miraoto.databinding.CustomToastBinding
import java.text.DecimalFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.regex.Pattern

object Utils {

    var SHARED_PREFERENCE_NAME = "miraoto"
    const val LOGOUT = 10001
    const val EDIT_USER_INFO = 10002

    fun String?.checkEmail(): Boolean {
        return this?.let { Patterns.EMAIL_ADDRESS.matcher(it).matches() } ?: false
    }

    fun String?.checkPassword(): Boolean {
        // 비밀번호 정규식 - 영문, 숫자, 특수 문자 각 1개 이상 포함 / 8~20자 사이
        val passwordPattern =
            Pattern.compile("^(?=.*[a-zA-Z])(?=.*[!@#\$%^*+=-])(?=.*[0-9]).{8,20}\$")
        return this?.let { passwordPattern.matcher(it).matches() } ?: false
    }

    fun String?.checkPhoneNumber(): Boolean {
        // 전화번호 정규식 - 0부터 시작, 숫자 / 10~11자 사이
        val phoneNumberPattern = Pattern.compile("^0(?=.*[0-9]).{9,10}\$")
        return this?.let { phoneNumberPattern.matcher(it).matches() } ?: false
    }

    fun String?.removeSpace(): String? {
        return this?.replace(" ", "")
    }

    fun setEmailTextFieldState(email: String?): TextFieldState {
        return when {
            email.isNullOrEmpty() -> TextFieldState.ACTIVE
            email.checkEmail() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR
        }
    }

    fun setPasswordTextFieldState(password: String?): TextFieldState {
        return when {
            password.isNullOrEmpty() -> TextFieldState.ACTIVE
            password.checkPassword() -> TextFieldState.CONFIRM
            else -> TextFieldState.ERROR
        }
    }

    fun currentDate(dateForm: String): String {
        return SimpleDateFormat(dateForm, Locale.JAPAN).format(Date())
    }

    fun calculateAge(dateOfBirth: Long): Int {
        val currentDate = currentDate("yyyyMMdd").toLong()
        val calculatedDate =
            if (currentDate <= dateOfBirth) "000000" else (currentDate - dateOfBirth).toString()
        return calculatedDate.take(if (calculatedDate.length == 6) 2 else 1).toInt()
    }

    fun AppCompatActivity.setStatusBar(rootView: View, hasPadding : Boolean = true) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        if(hasPadding) {
            var statusBarHeight = 0
            var navigationBarHeight = 0

            val statusBarId = resources.getIdentifier("status_bar_height", "dimen", "android")
            val navigationBarId =
                resources.getIdentifier("navigation_bar_height", "dimen", "android")
            if (statusBarId > 0) statusBarHeight = resources.getDimensionPixelSize(statusBarId)
            if (navigationBarId > 0) navigationBarHeight =
                resources.getDimensionPixelSize(navigationBarId)


            rootView.setPadding(
                rootView.paddingLeft,
                rootView.paddingTop + statusBarHeight,
                rootView.paddingRight,
                rootView.paddingBottom + navigationBarHeight
            )
        }
    }

    fun TextView.decimalText(amount: Long) {
        val decimalFormat = DecimalFormat("#,###円")
        text = decimalFormat.format(amount)
    }

    fun TextView.decimalTotalPrice(amount: Long) {
        val decimalFormat = DecimalFormat("合計 #,###円")
        text = decimalFormat.format(amount)
    }

    fun TextView.raisedAmountText(amount: Long, targetAmount: Long) {
        val decimalFormat = DecimalFormat("#,###円")
        val percent = if (amount > 0) (targetAmount / amount * 100).toInt() else 0
        text = "${decimalFormat.format(amount)}(${percent}%)"
    }

    fun TextView.dateText(originDate: String) {
        text = isoDatetoDate(originDate).toString() ?: "-"
    }

    fun isoDatetoDate(originDate: String): Date? {
        val SERVER_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'"
        val sdf = SimpleDateFormat(SERVER_DATE_FORMAT, Locale.getDefault())
        return sdf.parse(originDate)
    }

    fun dateToDateFormat(date: Date, dateFormat: String): Date? {
        val formatter = SimpleDateFormat(dateFormat, Locale.getDefault())
        val changeDate = formatter.format(date)
        return formatter.parse(changeDate)
    }

    fun dateToDateFormatString(date: Date, dateFormat: String): String {
        val formatter = SimpleDateFormat(dateFormat, Locale.getDefault())
        return formatter.format(date)
    }

    fun TextView.projectEndDateWithText(originDate: String) {

        text = dateToDateFormatString(isoDatetoDate(originDate)!!, "yyyy年MM月dd日")
    }

    fun TextView.projectLastDateHourWithText(originDate: String) {

    }

    fun dpToPx(context: Context, dp: Float): Int {
        val scale: Float = context.resources.displayMetrics.density
        return (dp * scale + 0.5f).toInt()
    }

    fun dpToPx(context: Context, dp: Int): Int {
        return (dp * context.resources.displayMetrics.density).toInt()
    }

    fun showSnackBar(view: View, window: Window, message: Int) {
        val snackBar = Snackbar.make(window.decorView, message, Snackbar.LENGTH_LONG)
        val snackBarBinding = DataBindingUtil.inflate<CustomToastBinding>(
            window.layoutInflater,
            R.layout.custom_toast,
            null,
            false
        )
        val snackBarLayout = snackBar.view as Snackbar.SnackbarLayout

        with(snackBarLayout) {
            val layoutParams = layoutParams as FrameLayout.LayoutParams

            layoutParams.gravity = Gravity.BOTTOM
            removeAllViews()
            setPadding(dpToPx(view.context, 20), 0, dpToPx(view.context, 20), dpToPx(view.context, 40))
            setBackgroundColor(ContextCompat.getColor(context, android.R.color.transparent))
            addView(snackBarBinding.root, 0)
        }
        snackBarBinding.toastMessage.setText(message)
        snackBar.animationMode = Snackbar.ANIMATION_MODE_FADE
        snackBar.show()
    }

    fun calcuratorDate(endOriginDate: String, isWithHour: Boolean = false): Long {
        var endDate =
            dateToDateFormat(isoDatetoDate(endOriginDate) ?: Date(), "yyyy-MM-dd HH-mm-ss")
                ?: return 0
        return if (isWithHour) {
            (endDate.time - Calendar.getInstance().time.time) / (1000 * 60 * 60)
        } else {
            (endDate.time - Calendar.getInstance().time.time) / (1000 * 60 * 60 * 24)
        }
    }

    fun TextView.setMultiMaxListText(originText: String, maxLine: Int) {
        var globalLayoutListener: OnGlobalLayoutListener? = null

        globalLayoutListener = OnGlobalLayoutListener {

            if (viewTreeObserver.isAlive) {
                text = if (maxLine < lineCount) {
                    val endPixedText = "···"
                    val lineEndIndex = layout.getLineEnd(maxLine - 1)
                    text.subSequence(0, lineEndIndex - (endPixedText.length))
                        .toString() + endPixedText
                } else {
                    originText
                }
            }
            viewTreeObserver.removeOnGlobalLayoutListener(globalLayoutListener)

        }
        viewTreeObserver.addOnGlobalLayoutListener(globalLayoutListener)

    }

    fun TextView.lastDateWithText(endOriginDate: String, isWithHour: Boolean = false) {

        text = if (isWithHour) {
            val lastDayHour = calcuratorDate(endOriginDate, true)
            val lastDay = lastDayHour / 24
            val lastHour = lastDayHour % 24

            String.format(
                context.getString(R.string.last_date_hour_text_format),
                lastDay,
                lastHour
            )
        } else {
            String.format(
                context.getString(R.string.last_date_text_format),
                calcuratorDate(endOriginDate)
            )
        }

    }

}