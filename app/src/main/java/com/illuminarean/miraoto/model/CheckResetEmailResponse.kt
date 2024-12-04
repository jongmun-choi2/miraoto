package com.illuminarean.miraoto.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CheckResetEmailResponse(
    val sent_count: Int
)