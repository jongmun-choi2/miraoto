package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Artist(
    @field:Json(name = "name")
    var name: String = "",
    @field:Json(name="description")
    var description : String = "",
    @field:Json(name="profile_image_url")
    var profileImageUrl : String? = "",
    @field:Json(name="message")
    var message : String = "",
    @field:Json(name="sub_name")
    var subName : String = ""
)