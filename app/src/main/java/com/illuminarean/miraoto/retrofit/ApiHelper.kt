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

interface ApiHelper {

    suspend fun refreshToken(refreshToken: RefreshTokenRequest) : Result<LoginResponse>
    suspend fun login(loginInfo: LoginRequest) : Result<LoginResponse>
    suspend fun sendEmailToSignUp(email: EmailRequest) : Result<CheckResetEmailResponse>
    suspend fun checkResetEmail(email: EmailRequest) : Result<CheckResetEmailResponse>
    suspend fun confirmEmailToSignUp(email: EmailRequest) : Result<MiraotoResponse>
    suspend fun confirmResetEmail(email: EmailRequest) : Result<MiraotoResponse>
    suspend fun signUp(userInfo: SignUpRequest) : Result<SignUpResponse>
    suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest) : Result<MiraotoResponse>
    suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest) : Result<MiraotoResponse>
    suspend fun getUserData() : Result<User>
    suspend fun updateUserData(userData: UpdateUserDataRequest) : Result<MiraotoResponse>
    suspend fun changePassword(changePasswordRequest: ChangePasswordRequest) : Result<Unit>
    suspend fun getProjectList(page:Int) : Result<ProjectListResponse>
    suspend fun getProjectDetail(id:Int) : Result<ProjectDetailResponse>
    suspend fun getRecentProjectList() : Result<RecentProjectListResponse>
}