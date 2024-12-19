package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.CheckResetEmailResponse
import com.illuminarean.miraoto.model.EmailRequest
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.model.SignUpResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    /**
     * 이메일로 로그인하기
     */
    @POST("/api/v1/auths/login")
    suspend fun login(@Body loginInfo: LoginRequest): Response<LoginResponse>

    /**
     * 회원가입 시 중복 체크를 위한 인증 메일 발송
     */
    @POST("/api/v1/users/email/verification")
    suspend fun sendEmailToSignUp(@Body email: EmailRequest): Response<CheckResetEmailResponse>

    /**
     * 비밀번호 재설정 시 메일 발송
     */
    @POST("/api/v1/auths/password/reset")
    suspend fun checkResetEmail(@Body email: EmailRequest): Response<CheckResetEmailResponse>

    /**
     * 회원가입 시 이메일 인증 상태 확인
     */
    @POST("/api/v1/users/email/verify/confirm")
    suspend fun confirmEmailToSignUp(@Body email: EmailRequest): Response<com.illuminarean.miraoto.model.Response>

    /**
     * 비밀번호 재설정 시 이메일 링크 처리 확인
     */
    @POST("/api/v1/auths/password/reset/confirm")
    suspend fun confirmResetEmail(@Body email: EmailRequest): Response<com.illuminarean.miraoto.model.Response>

    /**
     * 회원 가입
     */
    @POST("/api/v1/users")
    suspend fun signUp(@Body userInfo: SignUpRequest): Response<SignUpResponse>

    /**
     * 새 비밀번호 설정
     */
    @POST("/api/v1/auths/password/reset/complete")
    suspend fun setNewPassword(@Body setNewPassword: SetNewPasswordRequest): Response<com.illuminarean.miraoto.model.Response>

    /**
     * 이메일 인증 초기화
     */
    @POST("/api/v1/users/email/verification/reset")
    suspend fun resetEmailVerification(@Body setNewPassword: ResetEmailVerificationRequest): Response<com.illuminarean.miraoto.model.Response>
}