package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.CheckResetEmailResponse
import com.illuminarean.miraoto.model.EmailRequest
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.MiraotoResponse
import com.illuminarean.miraoto.model.ProjectDetailResponse
import com.illuminarean.miraoto.model.ProjectListResponse
import com.illuminarean.miraoto.model.RefreshTokenRequest
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.model.SignUpResponse
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import com.illuminarean.miraoto.model.User
import retrofit2.Response
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {
    override suspend fun refreshToken(refreshToken: RefreshTokenRequest): Response<LoginResponse> {
        return apiService.refreshToken(refreshToken)
    }

    override suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse> {
        return apiService.login(loginInfo)
    }

    override suspend fun sendEmailToSignUp(email: EmailRequest): Result<CheckResetEmailResponse> {
        return apiService.sendEmailToSignUp(email)
    }

    override suspend fun checkResetEmail(email: EmailRequest): Result<CheckResetEmailResponse> {
        return apiService.checkResetEmail(email)
    }

    override suspend fun confirmEmailToSignUp(email: EmailRequest): Response<MiraotoResponse> {
        return apiService.confirmEmailToSignUp(email)
    }

    override suspend fun confirmResetEmail(email: EmailRequest): Response<MiraotoResponse> {
        return apiService.confirmResetEmail(email)
    }

    override suspend fun signUp(userInfo: SignUpRequest): Response<SignUpResponse> {
        return apiService.signUp(userInfo)
    }

    override suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest): Response<MiraotoResponse> {
        return apiService.setNewPassword(setNewPassword)
    }

    override suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest): Response<MiraotoResponse> {
        return apiService.resetEmailVerification(resetEmailVerificationRequest)
    }

    override suspend fun getUserData(): Response<User> {
        return apiService.getUserData()
    }

    override suspend fun updateUserData(userData: UpdateUserDataRequest): Response<MiraotoResponse> {
        return apiService.updateUserData(userData)
    }

    override suspend fun changePassword(changePasswordRequest: ChangePasswordRequest): Result<Unit> {
        return apiService.changePassword(changePasswordRequest)
    }

    override suspend fun getProjectList(page: Int): Response<ProjectListResponse> {
        return apiService.getProjectList(page)
    }

    override suspend fun getProjectDetail(id: Int): Response<ProjectDetailResponse> {
        return apiService.getProjectDetail(id)
    }
}