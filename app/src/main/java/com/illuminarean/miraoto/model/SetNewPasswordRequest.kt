package com.illuminarean.miraoto.model

data class SetNewPasswordRequest(
    val confirm_password: String,
    val email: String,
    val password: String
)