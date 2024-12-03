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

    /**
     * 비밀번호 재설정 시 이메일 확인
     */
    @POST("/api/v1/auth/password/reset")
    suspend fun checkResetEmail(@Body email: String): Response<com.illuminarean.miraoto.model.Response>

    /**
     * 비밀번호 재설정 시 이메일 링크 처리 확인
     */
    @POST("/api/v1/auth/password/reset/confirm")
    suspend fun confirmResetEmail(@Body email: String): Response<com.illuminarean.miraoto.model.Response>
}