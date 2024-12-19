package com.illuminarean.miraoto.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SignUpRequest(
    val name: String,
    val email: String,
    val password: String,
    val confirm_password: String,
    val date_of_birth: String,
    val is_marketing_agree: Boolean
)
