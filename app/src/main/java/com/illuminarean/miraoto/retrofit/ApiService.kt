package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    /**
     * 이메일로 로그인하기
     */
    @POST("/api/v1/auth/login")
    suspend fun login(@Body loginInfo: LoginRequest): Response<LoginResponse>
}