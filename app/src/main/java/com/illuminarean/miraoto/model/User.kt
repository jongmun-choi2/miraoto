package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.time.LocalDateTime

@JsonClass(generateAdapter = true)
data class User(
    @field:Json(name = "id")
    val id: Int = -1,
    @field:Json(name = "name")
    val name: String = "",
    @field:Json(name = "email")
    val email: String = "",
    @field:Json(name="gender")
    val gender: String? = "",
    @field:Json(name="marketing_agree")
    val marketingAgree: Boolean = false,
    @field:Json(name="date_of_birth")
    val dateOfBirth: String = "",
    @field:Json(name="created_datetime")
    val createdDateTime: String = "",
    @field:Json(name="delivery")
    val delivery: Delivery = Delivery(),
    @field:Json(name="phone")
    val phone: String? = "",
    var isInit: Boolean = false

) {
    @JsonClass(generateAdapter = true)
    data class Delivery(
        @field:Json(name="address1")
        val address1: String? = "",
        @field:Json(name="address2")
        val address2: String? = "",
        @field:Json(name="city")
        val city: String? = "",
        @field:Json(name="postal_code")
        val postalCode: String? = "",
        @field:Json(name="province")
        val province: String? = "",
        @field:Json(name="receiver_name")
        val receiverName: String? = "",
        @field:Json(name="receiver_phone")
        val receiverPhone: String? = ""
    )
}