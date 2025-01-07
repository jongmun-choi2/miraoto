package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.CheckResetEmailResponse
import com.illuminarean.miraoto.model.EmailRequest
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.MiraotoResponse
import com.illuminarean.miraoto.model.ProjectDetailResponse
import com.illuminarean.miraoto.model.ProjectListResponse
import com.illuminarean.miraoto.model.RecentProjectListResponse
import com.illuminarean.miraoto.model.RefreshTokenRequest
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.model.SignUpResponse
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    /**
     * AccessToken 갱신
     */
    @POST("/api/v1/auths/refresh-token")
    suspend fun refreshToken(@Body refreshToken: RefreshTokenRequest): Response<LoginResponse>

    /**
     * 이메일로 로그인하기
     */
    @POST("/api/v1/auths/login")
    suspend fun login(@Body loginInfo: LoginRequest): Response<LoginResponse>

    /**
     * 회원가입 시 중복 체크를 위한 인증 메일 발송
     */
    @POST("/api/v1/users/email/verification")
    suspend fun sendEmailToSignUp(@Body email: EmailRequest): Result<CheckResetEmailResponse>

    /**
     * 비밀번호 재설정 시 메일 발송
     */
    @POST("/api/v1/auths/password/reset")
    suspend fun checkResetEmail(@Body email: EmailRequest): Result<CheckResetEmailResponse>

    /**
     * 회원가입 시 이메일 인증 상태 확인
     */
    @POST("/api/v1/users/email/verify/confirm")
    suspend fun confirmEmailToSignUp(@Body email: EmailRequest): Response<MiraotoResponse>

    /**
     * 비밀번호 재설정 시 이메일 링크 처리 확인
     */
    @POST("/api/v1/auths/password/reset/confirm")
    suspend fun confirmResetEmail(@Body email: EmailRequest): Response<MiraotoResponse>

    /**
     * 회원 가입
     */
    @POST("/api/v1/users")
    suspend fun signUp(@Body userInfo: SignUpRequest): Response<SignUpResponse>

    /**
     * 새 비밀번호 설정
     */
    @POST("/api/v1/auths/password/reset/complete")
    suspend fun setNewPassword(@Body setNewPassword: SetNewPasswordRequest): Response<MiraotoResponse>

    /**
     * 이메일 인증 초기화
     */
    @POST("/api/v1/users/email/verification/reset")
    suspend fun resetEmailVerification(@Body setNewPassword: ResetEmailVerificationRequest): Response<MiraotoResponse>

    /**
     * User 데이터 받아 오기
     */
    @GET("/api/v1/users/me")
    suspend fun getUserData(): Response<User>

    /**
     * User 데이터 수정하기
     */
    @PUT("/api/v1/users/me")
    suspend fun updateUserData(@Body userData: UpdateUserDataRequest): Response<MiraotoResponse>

    /**
     * 비밀번호 변경
     */
    @PATCH("/api/v1/users/me/password")
    suspend fun changePassword(@Body passwordRequest: ChangePasswordRequest): Result<Unit>
    
    /**
     * 프로젝트 리스트 조회
     */
    @GET("/api/v1/projects")
    suspend fun getProjectList(@Query("page") page : Int, @Query("limit") limit : Int = 20): Response<ProjectListResponse>

    /**
     * 프로젝트 상세 조회
 */
    @GET("/api/v1/projects/{id}")
    suspend fun getProjectDetail(@Path("id") id : Int): Response<ProjectDetailResponse>

    /**
     * 최근 프로젝트 리스트 조회
     */
    @GET("/api/v1/projects/recently-viewed")
    suspend fun getRecentProjectList() : Response<RecentProjectListResponse>
}