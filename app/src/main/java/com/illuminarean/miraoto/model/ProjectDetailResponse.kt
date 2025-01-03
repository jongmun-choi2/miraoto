package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProjectDetailResponse(
    @field:Json(name = "artist")
    var artist: Artist = Artist(),
    @field:Json(name="delivery_start_date")
    var deliveryStartDate : String? = "",
    @field:Json(name="description")
    var description : String? = "",
    @field:Json(name = "end_datetime")
    var endDateTime: String = "",
    @field:Json(name = "id")
    var id : Int = -1,
    @field:Json(name = "name")
    var name: String = "",
    @field:Json(name = "raised_amount")
    var raised_amount: Long = -1,
    @field:Json(name = "start_datetime")
    var startDateTime: String = "",
    @field:Json(name = "status")
    var status: String = "",
    @field:Json(name = "target_amount")
    var target_amount: Long = 0,
    @field:Json(name = "thumbnail_file")
    var thumbnailUrl: String? = null,
    @field:Json(name = "unit_price")
    var unitPrice: Long = -1
) {

}