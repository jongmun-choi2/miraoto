package com.illuminarean.miraoto.model

data class ResetEmailVerificationRequest(
    val email: String,
    val type: String
)