package com.illuminarean.miraoto.repository

import com.illuminarean.miraoto.retrofit.ApiHelper
import javax.inject.Inject

class ProjectRepository @Inject constructor(private val apiHelper: ApiHelper) : BaseRepository(apiHelper) {
    suspend fun getProjectList(page: Int) = apiHelper.getProjectList(page)
    suspend fun getProjectDetail(id: Int) = apiHelper.getProjectDetail(id)
}