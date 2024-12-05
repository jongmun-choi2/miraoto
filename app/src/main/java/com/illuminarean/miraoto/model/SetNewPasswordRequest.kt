package com.illuminarean.miraoto.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SetNewPasswordRequest(
    val confirm_password: String,
    val email: String,
    val password: String
)