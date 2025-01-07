package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.ChangePasswordRequest
import com.illuminarean.miraoto.model.CheckResetEmailResponse
import com.illuminarean.miraoto.model.EmailRequest
import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.RefreshTokenRequest
import com.illuminarean.miraoto.model.ResetEmailVerificationRequest
import com.illuminarean.miraoto.model.SetNewPasswordRequest
import com.illuminarean.miraoto.model.SignUpRequest
import com.illuminarean.miraoto.model.UpdateUserDataRequest
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {
    override suspend fun refreshToken(refreshToken: RefreshTokenRequest) = apiService.refreshToken(refreshToken)

    override suspend fun login(loginInfo: LoginRequest) = apiService.login(loginInfo)

    override suspend fun sendEmailToSignUp(email: EmailRequest) = apiService.sendEmailToSignUp(email)

    override suspend fun checkResetEmail(email: EmailRequest) = apiService.checkResetEmail(email)

    override suspend fun confirmEmailToSignUp(email: EmailRequest) = apiService.confirmEmailToSignUp(email)

    override suspend fun confirmResetEmail(email: EmailRequest)= apiService.confirmResetEmail(email)

    override suspend fun signUp(userInfo: SignUpRequest) = apiService.signUp(userInfo)

    override suspend fun setNewPassword(setNewPassword: SetNewPasswordRequest) = apiService.setNewPassword(setNewPassword)

    override suspend fun resetEmailVerification(resetEmailVerificationRequest: ResetEmailVerificationRequest) = apiService.resetEmailVerification(resetEmailVerificationRequest)

    override suspend fun getUserData() = apiService.getUserData()

    override suspend fun updateUserData(userData: UpdateUserDataRequest) = apiService.updateUserData(userData)

    override suspend fun getProjectList(page: Int) = apiService.getProjectList(page)

    override suspend fun getProjectDetail(id: Int) = apiService.getProjectDetail(id)

    override suspend fun getRecentProjectList() = apiService.getRecentProjectList()

    override suspend fun changePassword(changePasswordRequest: ChangePasswordRequest) = apiService.changePassword(changePasswordRequest)
}