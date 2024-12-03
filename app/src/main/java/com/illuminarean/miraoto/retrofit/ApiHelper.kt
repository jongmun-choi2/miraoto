package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import retrofit2.Response

interface ApiHelper {

    suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse>
    suspend fun checkResetEmail(email: String) : Response<com.illuminarean.miraoto.model.Response>
    suspend fun confirmResetEmail(email: String) : Response<com.illuminarean.miraoto.model.Response>
}