package com.illuminarean.miraoto.repository

import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.MiraotoResponse
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.retrofit.ApiHelper
import javax.inject.Inject

class UserRepository @Inject constructor(private val apiHelper: ApiHelper) : BaseRepository(apiHelper) {

    suspend fun updateUserData(userData: UpdateUserDataRequest) : retrofit2.Response<MiraotoResponse> {
        return apiHelper.updateUserData(userData)
    }

    suspend fun changePassword(passwordRequest: ChangePasswordRequest) : Result<Unit> {
        return apiHelper.changePassword(passwordRequest)
    }
}