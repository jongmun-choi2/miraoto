package com.illuminarean.miraoto

import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.illuminarean.miraoto.MUFApplication.Companion.context
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.utils.Utils

object MiraotoEncryptedSharedPreferencesHelper {
    private val masterKeyAlias = MasterKey
        .Builder(context, MasterKey.DEFAULT_MASTER_KEY_ALIAS)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()
    private val userInfoSharedPreferences: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        Utils.SHARED_PREFERENCE_NAME,
        masterKeyAlias,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )
    private val checkPermissionSharedPreferences: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        "checkPermission",
        masterKeyAlias,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun setUserInfo(info : User) {
        userInfoSharedPreferences.edit().putString("name", info.name).apply()
        userInfoSharedPreferences.edit().putString("email", info.email).apply()
        userInfoSharedPreferences.edit().putInt("id", info.id).apply()
        userInfoSharedPreferences.edit().putString("gender", info.gender).apply()
        userInfoSharedPreferences.edit().putBoolean("marketingAgree", info.marketingAgree).apply()
        userInfoSharedPreferences.edit().putString("phone", info.phone).apply()
        userInfoSharedPreferences.edit().putString("created_datetime", info.createdDateTime).apply()
        userInfoSharedPreferences.edit().putString("date_of_birth", info.dateOfBirth).apply()
        userInfoSharedPreferences.edit().putString("address1", info.delivery.address1).apply()
        userInfoSharedPreferences.edit().putString("address2", info.delivery.address2).apply()
        userInfoSharedPreferences.edit().putString("city", info.delivery.city).apply()
        userInfoSharedPreferences.edit().putString("postal_code", info.delivery.postalCode).apply()
        userInfoSharedPreferences.edit().putString("province", info.delivery.province).apply()
        userInfoSharedPreferences.edit().putString("receiver_name", info.delivery.receiverName).apply()
        userInfoSharedPreferences.edit().putString("receiver_phone", info.delivery.receiverPhone).apply()
    }

    fun setToken(tokenInfo : LoginResponse) {
        userInfoSharedPreferences.edit().putString("accessToken", tokenInfo.accessToken).apply()
        userInfoSharedPreferences.edit().putString("refreshToken", tokenInfo.refreshToken).apply()
    }

    fun getUserData() : User {
        return User(
            id = getInt("id"),
            name = getString("name"),
            email = getString("email"),
            marketingAgree = getBoolean("marketingAgree"),
            phone = getString("phone"),
            createdDateTime = getString("created_datetime"),
            dateOfBirth = getString("date_of_birth"),
            delivery = User.Delivery(
                address1 = getString("address1"),
                address2 = getString("address2"),
                city = getString("city"),
                postalCode = getString("postal_code"),
                province = getString("province"),
                receiverName = getString("receiver_name"),
                receiverPhone = getString("receiver_phone")
            ),
            gender = getString("gender")
        )
    }

    fun removeData() {
        userInfoSharedPreferences.edit().clear().apply()
    }

    fun getCheckPermission(key: String): Int {
        return checkPermissionSharedPreferences.getInt(key, 0)
    }
    fun setCheckPermission(key: String) {
        val count = checkPermissionSharedPreferences.getInt(key, 0)
        checkPermissionSharedPreferences.edit().putInt(key, count + 1).apply()
    }

    fun getString(key: String): String {
        return userInfoSharedPreferences.getString(key, "") ?: ""
    }
    fun getInt(key: String): Int {
        return userInfoSharedPreferences.getInt(key, 0)
    }
    fun getBoolean(key: String): Boolean {
        return userInfoSharedPreferences.getBoolean(key, false)
    }

    fun putString(key: String, value: String) {
        userInfoSharedPreferences.edit().putString(key, value).apply()
    }
    fun putInt(key: String, value: Int) {
        userInfoSharedPreferences.edit().putInt(key, value).apply()
    }
    fun putBoolean(key: String, value: Boolean) {
        userInfoSharedPreferences.edit().putBoolean(key, value).apply()
    }

    fun getStringSet(key : String) : Set<String> {
        return userInfoSharedPreferences.getStringSet(key, setOf<String>()) ?: setOf()
    }

    fun remove(key: String) {
        userInfoSharedPreferences.edit().remove(key).apply()
    }
}