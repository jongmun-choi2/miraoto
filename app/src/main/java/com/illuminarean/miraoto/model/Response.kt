package com.illuminarean.miraoto.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Response(
    val code: String,
    val message: String
)