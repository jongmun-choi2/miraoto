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
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {

    override suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse> {
        return apiService.login(loginInfo)
    }

    override suspend fun sendEmailToSignUp(email: EmailRequest): Response<CheckResetEmailResponse> {
        return apiService.sendEmailToSignUp(email)
    }

    override suspend fun checkResetEmail(email: EmailRequest): Response<CheckResetEmailResponse> {
        return apiService.checkResetEmail(email)
    }

    override suspend fun confirmEmailToSignUp(email: EmailRequest): Response<com.illuminarean.miraoto.model.Response> {
        return apiService.confirmEmailToSignUp(email)
    }

    override suspend fun confirmResetEmail(email: EmailRequest): Response<com.illuminarean.miraoto.model.Response> {
        return apiService.confirmResetEmail(email)
    }

    override suspend fun signUp(userInfo: SignUpRequest): Response<SignUpResponse> {
        return apiService.signUp(userInfo)
    }

    override suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest): Response<com.illuminarean.miraoto.model.Response> {
        return apiService.setNewPassword(setNewPassword)
    }

    override suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest): Response<com.illuminarean.miraoto.model.Response> {
        return apiService.resetEmailVerification(resetEmailVerificationRequest)
    }
}