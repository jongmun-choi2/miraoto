package com.illuminarean.miraoto.repository

import com.illuminarean.miraoto.model.CheckResetEmailResponse
import com.illuminarean.miraoto.model.EmailRequest
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.model.SignUpResponse
import com.illuminarean.miraoto.retrofit.ApiHelper
import retrofit2.Response
import javax.inject.Inject

class LoginRepository @Inject constructor(private val apiHelper: ApiHelper) : BaseRepository(apiHelper) {

    suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse> {
        return apiHelper.login(loginInfo)
    }

    suspend fun sendEmailToSignUp(email: String) : Response<CheckResetEmailResponse> {
        return apiHelper.sendEmailToSignUp(EmailRequest(email))
    }

    suspend fun checkResetEmail(email: String) : Response<CheckResetEmailResponse> {
        return apiHelper.checkResetEmail(EmailRequest(email))
    }

    suspend fun confirmEmailToSignUp(email: String) : Response<com.illuminarean.miraoto.model.Response> {
        return apiHelper.confirmEmailToSignUp(EmailRequest(email))
    }

    suspend fun confirmResetEmail(email: String) : Response<com.illuminarean.miraoto.model.Response> {
        return apiHelper.confirmResetEmail(EmailRequest(email))
    }

    suspend fun signUp(userInfo: SignUpRequest) : Response<SignUpResponse> {
        return apiHelper.signUp(userInfo)
    }

    suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest) : Response<com.illuminarean.miraoto.model.Response> {
        return apiHelper.setNewPassword(setNewPassword)
    }

    suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest) : Response<com.illuminarean.miraoto.model.Response> {
        return apiHelper.resetEmailVerification(resetEmailVerificationRequest)
    }
}