package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ChangePasswordRequest(
    @field:Json(name = "confirm_new_password")
    val confirmNewPassword: String,
    @field:Json(name = "current_password")
    val currentPassword: String,
    @field:Json(name = "new_password")
    val newPassword: String
)