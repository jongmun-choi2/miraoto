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

interface ApiHelper {

    suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse>
    suspend fun sendEmailToSignUp(email: EmailRequest) : Response<CheckResetEmailResponse>
    suspend fun checkResetEmail(email: EmailRequest) : Response<CheckResetEmailResponse>
    suspend fun confirmEmailToSignUp(email: EmailRequest) : Response<com.illuminarean.miraoto.model.Response>
    suspend fun confirmResetEmail(email: EmailRequest) : Response<com.illuminarean.miraoto.model.Response>
    suspend fun signUp(userInfo: SignUpRequest) : Response<SignUpResponse>
    suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest) : Response<com.illuminarean.miraoto.model.Response>
    suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest) : Response<com.illuminarean.miraoto.model.Response>
}