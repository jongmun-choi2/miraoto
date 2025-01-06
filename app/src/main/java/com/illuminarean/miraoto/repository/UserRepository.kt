package com.illuminarean.miraoto.repository

import com.illuminarean.miraoto.retrofit.ApiHelper
import javax.inject.Inject
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.model.MiraotoResponse

class UserRepository @Inject constructor(private val apiHelper: ApiHelper) : BaseRepository(apiHelper) {

    suspend fun updateUserData(userData: UpdateUserDataRequest) = apiHelper.updateUserData(userData)
    suspend fun getRecentProjectList() = apiHelper.getRecentProjectList()
}