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

interface ApiHelper {

    suspend fun refreshToken(refreshToken: RefreshTokenRequest) : Response<LoginResponse>
    suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse>
    suspend fun sendEmailToSignUp(email: EmailRequest) : Result<CheckResetEmailResponse>
    suspend fun checkResetEmail(email: EmailRequest) : Result<CheckResetEmailResponse>
    suspend fun confirmEmailToSignUp(email: EmailRequest) : Response<MiraotoResponse>
    suspend fun confirmResetEmail(email: EmailRequest) : Response<MiraotoResponse>
    suspend fun signUp(userInfo: SignUpRequest) : Response<SignUpResponse>
    suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest) : Response<MiraotoResponse>
    suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest) : Response<MiraotoResponse>
    suspend fun getUserData() : Response<User>
    suspend fun updateUserData(userData: UpdateUserDataRequest) : Response<MiraotoResponse>
    suspend fun changePassword(changePasswordRequest: ChangePasswordRequest) : Result<Unit>
    suspend fun getProjectList(page:Int) : Response<ProjectListResponse>
    suspend fun getProjectDetail(id:Int) : Response<ProjectDetailResponse>
    suspend fun getRecentProjectList() : Response<RecentProjectListResponse>
}