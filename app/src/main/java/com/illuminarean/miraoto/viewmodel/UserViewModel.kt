package com.illuminarean.miraoto.viewmodel

import android.app.Application
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel

import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    application: Application,
    private val repository: UserRepository
) : BaseViewModel(application) {

    fun getUserData() {
        if(MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) getUserInfo(repository)
        else _userData.value = User(isInit = true)
    }

    fun isLogin() : Boolean {
        return userData.value.id!= -1
    }

}