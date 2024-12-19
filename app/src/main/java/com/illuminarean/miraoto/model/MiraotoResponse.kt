package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MiraotoResponse(
    @field:Json(name = "code")
    val code: String,
    @field:Json(name = "message")
    val message: String
)