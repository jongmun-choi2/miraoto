package com.illuminarean.miraoto.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ResetEmailVerificationRequest(
    val email: String,
    val type: String? = null
)