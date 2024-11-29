package com.illuminarean.miraoto.retrofit

import com.illuminarean.miraoto.model.LoginRequest
import com.illuminarean.miraoto.model.LoginResponse
import retrofit2.Response
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {

    override suspend fun login(loginInfo: LoginRequest) : Response<LoginResponse> {
        return apiService.login(loginInfo)
    }
}