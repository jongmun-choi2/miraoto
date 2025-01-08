package com.illuminarean.miraoto.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.model.User
import com.illuminarean.miraoto.repository.BaseRepository
import com.illuminarean.miraoto.retrofit.NetworkException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException

abstract class BaseViewModel(application: Application) : AndroidViewModel(application) {

    val _networkDisconnect = MutableStateFlow<Boolean>(false)
    val networkDisconnect: StateFlow<Boolean>
        get() = _networkDisconnect

    private val _refreshTokenExpiration = MutableStateFlow(false)
    val refreshTokenExpiration: StateFlow<Boolean>
        get() = _refreshTokenExpiration

    private val _loading = MutableStateFlow(false)
    val loading : StateFlow<Boolean>
        get() = _loading

    val _userData = MutableStateFlow<User>(value = User())
    val userData: StateFlow<User>
        get() = _userData

    lateinit var prevUnit: () -> Unit

    private var requestRefresh = false

    fun setUserData(userData: User) {
        viewModelScope.launch {
            _userData.emit(userData)
        }
    }

    fun refreshToken(repository: BaseRepository, operation: () -> Unit) {
        viewModelScope.launch {
            try {
                if (!requestRefresh) {
                    requestRefresh = true
                    val refreshToken = MiraotoEncryptedSharedPreferencesHelper.getString("refreshToken")

                    repository.refreshToken(refreshToken).onSuccess { tokenInfo ->
                        _loading.emit(false)
                        MiraotoEncryptedSharedPreferencesHelper.setToken(tokenInfo)
                        operation()
                    }.onFailure {
                        _loading.emit(false)
                        MiraotoEncryptedSharedPreferencesHelper.removeData()
                        _userData.emit(User(isInit = true))
                    }
                } else {
                    do {
                        requestRefresh = false
                    } while (requestRefresh)
                    _loading.emit(false)
                    operation()
                }
            }catch (e: UnknownHostException) {
                _loading.emit(false)
                _networkDisconnect.emit(true)
            } catch (e: SocketTimeoutException) {
                _loading.emit(false)
                _networkDisconnect.emit(true)
            } finally {
                requestRefresh = false
            }
        }
    }

    fun getUserInfo(repository: BaseRepository) {
        viewModelScope.launch {
            try {
                _loading.emit(true)
                prevUnit = { getUserInfo(repository) }
                repository.getUserData().onSuccess { userData ->
                    _loading.emit(false)
                    MiraotoEncryptedSharedPreferencesHelper.setUserInfo(userData)
                    _userData.emit(userData.copy(isInit = true))
                }.onFailure {
                    when (it) {
                        is NetworkException -> {
                            when (it.code) {
                                "11001" -> refreshToken(repository, prevUnit)
                            }
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                _loading.emit(false)
                _networkDisconnect.emit(true)
            } catch (e: SocketTimeoutException) {
                _loading.emit(false)
                _networkDisconnect.emit(true)
            }
        }
    }

    fun loadUserData() {
        viewModelScope.launch {
            _userData.emit(MiraotoEncryptedSharedPreferencesHelper.getUserData())
        }


    }

    fun setNetworkDisconnect(value: Boolean) {
        viewModelScope.launch {
            _networkDisconnect.emit(value)
        }
    }
}