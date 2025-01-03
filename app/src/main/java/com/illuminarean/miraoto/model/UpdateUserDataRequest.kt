package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdateUserDataRequest(
    @field:Json(name = "name")
    val name: String = "",
    @field:Json(name="gender")
    val gender: String? = "",
    @field:Json(name="date_of_birth")
    val dateOfBirth: String? = "",
    @field:Json(name="delivery")
    val delivery: User.Delivery = User.Delivery(),
    @field:Json(name="phone")
    val phone: String? = ""
)