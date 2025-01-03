package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProjectListResponse(
    @field:Json(name = "current_page")
    var currentPage: Int = -1,
    @field:Json(name = "items")
    var items: List<ProjectItem> = List(0) { ProjectItem(Artist(), "", -1, "", "", "", "", -1, -1) },
    @field:Json(name = "limit")
    var limit: Int =-1,
    @field:Json(name = "total")
    var total: Int = -1,
    @field:Json(name = "total_pages")
    var totalPages: Int = -1
) {
    @JsonClass(generateAdapter = true)
    data class ProjectItem(
        @field:Json(name = "artist")
        var artist: Artist,
        @field:Json(name = "end_datetime")
        var endDateTime: String,
        @field:Json(name = "id")
        var id : Int,
        @field:Json(name = "name")
        var name: String,
        @field:Json(name = "start_datetime")
        var startDateTime: String,
        @field:Json(name = "thumbnail_image_url")
        var thumbnailUrl: String?,
        @field:Json(name = "status")
        var status: String,
        @field:Json(name = "target_amount")
        var target_amount: Long,
        @field:Json(name = "raised_amount")
        var raised_amount: Long
    )

    @JsonClass(generateAdapter = true)
    data class Artist(
        @field:Json(name = "name")
        var name: String = ""
    )
}
