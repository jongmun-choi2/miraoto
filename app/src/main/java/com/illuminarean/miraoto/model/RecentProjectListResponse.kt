package com.illuminarean.miraoto.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RecentProjectListResponse(
    @field:Json(name = "items")
    val items: List<RecentProjectListItem> = listOf<RecentProjectListItem>()
) {

    @JsonClass(generateAdapter = true)
    data class RecentProjectListItem(
        @field:Json(name = "id")
        val id: Int,
        @field:Json(name = "name")
        val name: String,
        @field:Json(name = "thumbnail_file")
        val thumbnailFile: String,
        @field:Json(name = "created_datetime")
        val createdDateTime: String,
    )

}