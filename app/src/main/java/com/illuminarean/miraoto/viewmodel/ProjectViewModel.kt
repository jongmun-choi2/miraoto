package com.illuminarean.miraoto.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.illuminarean.miraoto.model.ProjectDetailResponse
import com.illuminarean.miraoto.model.ProjectListResponse
import com.illuminarean.miraoto.repository.ProjectRepository
import com.illuminarean.miraoto.retrofit.NetworkException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class ProjectViewModel @Inject constructor(
    application: Application,
    private val repository: ProjectRepository,
) : BaseViewModel(application) {

    private var currentPage = 1
    private var lastPage = -1
    private var totalProjectCount = -1

    private var _projectList = MutableStateFlow<MutableList<ProjectListResponse.ProjectItem>>(mutableListOf())
    val projectList : StateFlow<MutableList<ProjectListResponse.ProjectItem>>
        get() = _projectList

    private var _projectDetail = MutableStateFlow<ProjectDetailResponse>(ProjectDetailResponse())
    val projectDetail : StateFlow<ProjectDetailResponse>
        get() = _projectDetail

    fun getProjectList() {
        if(currentPage >1 && currentPage > lastPage) return
        viewModelScope.launch {
            try {
                val response = repository.getProjectList(currentPage).onSuccess { response ->
                    currentPage++
                    response.let {
                        lastPage = it.totalPages
                        totalProjectCount = it.total
                        val projectList = _projectList.value.toMutableList()
                        projectList.addAll(it.items)
                        _projectList.emit(projectList)
                    }
                }.onFailure {
                    when (it) {
                        is NetworkException -> {
                            when (it.code) {
                                "11001" -> refreshToken(repository, { getProjectList() })
                            }
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setNetworkDisconnect(true)
            } catch (e: SocketTimeoutException) {
                setNetworkDisconnect(true)
            }
        }

    }

    fun getProjectDetail(id: Int) {
        viewModelScope.launch {
            try {
                repository.getProjectDetail(id).onSuccess { response ->
                    response.let {
                        _projectDetail.emit(it)
                    }
                }.onFailure {
                    when(it) {
                        is NetworkException -> {
                            when (it.code) {
                                "11001" -> refreshToken(repository, { getProjectDetail(id) })
                            }
                        }
                    }
                }
            } catch (e: UnknownHostException) {
                setNetworkDisconnect(true)
            } catch (e: SocketTimeoutException) {
                setNetworkDisconnect(true)
            }
        }
    }

    fun getProjectDetailInfo() : ProjectDetailResponse {
        return projectDetail.value
    }

    fun getProjectDetailTotalRiseAmount() : Long {
        return projectDetail.value.target_amount
    }

    fun getTotalProjectCount() = totalProjectCount
}