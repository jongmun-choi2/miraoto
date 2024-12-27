package com.illuminarean.miraoto.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.RefreshTokenRequest
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.retrofit.ApiHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import retrofit2.Response
import javax.inject.Inject

open class BaseRepository @Inject constructor(private val apiHelper: ApiHelper) {
    suspend fun refreshToken(refreshToken: String) : Response<LoginResponse> {
        return apiHelper.refreshToken(RefreshTokenRequest(refreshToken))
    }

    suspend fun getUserData() : Response<User> {
        return apiHelper.getUserData()
    }
}