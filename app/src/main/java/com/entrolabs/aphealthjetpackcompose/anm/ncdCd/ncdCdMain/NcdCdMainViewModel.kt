package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ncdCdMain

import android.app.Application
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdCountsBody
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdStatusBody
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.entrolabs.aphealthjetpackcompose.network.ApiState
import com.entrolabs.aphealthjetpackcompose.network.isSuspendRequestCallSuccess
import com.entrolabs.aphealthjetpackcompose.utils.isNetworkAvailable
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Chakri on 14,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
@HiltViewModel
class NcdCdMainViewModel @Inject constructor(
        private val repo: NcdCdMainRepo,
        private val app: Application
) : ViewModel() {
    private val _isNetworkAvailable: MutableState<Boolean> = mutableStateOf(false)
    val isNetworkAvailable: State<Boolean> = _isNetworkAvailable

    private val _countsData = MutableStateFlow<ApiState>(ApiState.Empty)
    val countsData = _countsData.asStateFlow()


    private val _loading = MutableStateFlow<ApiState>(ApiState.Empty)
    val loading = _loading.asStateFlow()

    init {
        viewModelScope.launch {
            delay(800L)
            getNcdCdStatus()
        }
    }

    fun getNcdCdStatus() {
        viewModelScope.launch {
            testNetwork()
            _loading.emit(ApiState.Loading)
            repo.getNcdCdStatus<Any>(NcdCdStatusBody("true"))
                .isSuspendRequestCallSuccess(
                        success = {
                            _loading.emit(ApiState.Empty)
                            getCountsData()
                        },
                        failure = { apiResponse, responseResult ->
                            _loading.emit(ApiState.Empty)
                        },
                        unAuthorised = {
                            _loading.emit(ApiState.Empty)
                        })
        }
    }

    fun getCountsData() {
        viewModelScope.launch {
            testNetwork()
            _loading.emit(ApiState.Loading)
            repo.getCountsData(
                    NcdCdCountsBody(
                            ncdcd_3_status_counts = "true",
                            username = ApiConstants.username,
                            userlevel = ApiConstants.userLevel.toString()
                    )
            )
                .isSuspendRequestCallSuccess(
                        success = {
                            _countsData.emit(ApiState.Success(it?.data))
                        },
                        failure = { apiResponse, responseResult ->
                            _countsData.emit(ApiState.Failure(apiResponse?.error?:app.getString(R.string.something_went_wrong)))
                        },
                        unAuthorised = {

                        })
            _loading.emit(ApiState.Empty)
        }
    }

    suspend fun testNetwork() {
        val isNotConnected = app.isNetworkAvailable()
            .not()
        _isNetworkAvailable.value = isNotConnected
        if (isNotConnected) {
            delay(timeMillis = 2000)
            testNetwork()
        }
    }
}