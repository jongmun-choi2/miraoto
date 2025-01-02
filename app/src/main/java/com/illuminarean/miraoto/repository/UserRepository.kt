package com.illuminarean.miraoto.repository

import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.retrofit.ApiHelper
import retrofit2.Response
import javax.inject.Inject

class UserRepository @Inject constructor(private val apiHelper: ApiHelper) : BaseRepository(apiHelper) {



}