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
        // thumbnailFile이 null로 들어오는 경우가 있음. 추후에 non-null로 수정 필요함.
        val thumbnailFile: String?,
        @field:Json(name = "created_datetime")
        val createdDateTime: String,
    )

}