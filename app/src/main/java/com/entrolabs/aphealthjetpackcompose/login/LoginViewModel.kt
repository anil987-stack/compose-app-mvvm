package com.entrolabs.aphealthjetpackcompose.login

import android.annotation.SuppressLint
import android.app.Application
import android.provider.Settings
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.login.model.GetLoginResponse
import com.entrolabs.aphealthjetpackcompose.login.model.LoginBody
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.entrolabs.aphealthjetpackcompose.network.ApiState
import com.entrolabs.aphealthjetpackcompose.network.isSuspendRequestCallSuccess
import com.entrolabs.aphealthjetpackcompose.utils.getVersionName
import com.entrolabs.aphealthjetpackcompose.utils.isNetworkAvailable
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Chakri on 03,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@HiltViewModel
class LoginViewModel @Inject constructor(
        private val app: Application,
        private val repo: LoginRepo
) : ViewModel() {
    private val _loading = MutableStateFlow<ApiState>(ApiState.Empty)
    val loading = _loading.asStateFlow()

    private val _isLoginSuccess = MutableStateFlow<ApiState>(ApiState.Empty)
    val isLoginSuccess = _isLoginSuccess.asStateFlow()

    private val _isNetworkAvailable: MutableState<Boolean> = mutableStateOf(false)
    val isNetworkAvailable: State<Boolean> = _isNetworkAvailable

    private val _isAutoLoginFailed: MutableState<Boolean> = mutableStateOf(false)
    val isAutoLoginFailed: State<Boolean> = _isAutoLoginFailed


    @Inject
    lateinit var dataStore: PreferenceStore

    suspend fun getUserData() {
        if (dataStore.getSuspendString(PreferenceStore.USER_NAME)
                .isBlank()
                .not()) {
            if (dataStore.getSuspendString(PreferenceStore.PASSWORD)
                    .isBlank()
                    .not()) {
                val userName = dataStore.getSuspendString(PreferenceStore.USER_NAME)
                val password = dataStore.getSuspendString(PreferenceStore.PASSWORD)
                validateLoginDetails(
                        userName,
                        password
                ) { userName, password ->
                    _isAutoLoginFailed.value = false
                }
                _isAutoLoginFailed.value = true
            } else {
                _isAutoLoginFailed.value = false
            }
        } else {
            _isAutoLoginFailed.value = false
        }
    }


    fun validateLoginDetails(
            userName: String,
            password: String,
            isValidateSuccess: (Boolean, Boolean) -> Unit
    ) {
        viewModelScope.launch {
            testNetwork()
            _loading.emit(ApiState.Loading)
            if (userName.isBlank() && (password.isBlank() || password.equals(
                        "null",
                        true
                ))) {
                isValidateSuccess.invoke(
                        true,
                        true
                )
                return@launch
            }
            if (userName.isBlank()) {
                isValidateSuccess.invoke(
                        true,
                        false
                )
                return@launch
            }
            if (password.isBlank() || password.equals(
                        "null",
                        true
                )) {
                isValidateSuccess.invoke(
                        false,
                        true
                )
                return@launch
            }


            val loginBody = LoginBody(
                    login = "true",
                    password = password,
                    username = userName
            )
            repo.getLoginData(
                    loginBody
            )
                .isSuspendRequestCallSuccess(
                        success = {
                            if (it != null && it.data != null && it.token.isNullOrBlank()
                                    .not()) {
                                val loginData = it.data.lastOrNull()
                                storeDataInDataStore(
                                        password,
                                        loginData,
                                        it.token
                                )
                                setGlobalVariables(
                                        loginData,
                                        it.token
                                )
                                _isLoginSuccess.emit(ApiState.Success(it))
                            } else {
                                _isAutoLoginFailed.value = false
                                _isLoginSuccess.emit(ApiState.Failure(it?.error ?: app.getString(R.string.something_went_wrong)))
                            }
                        },
                        failure = { apiResponse, responseResult ->
                            _isAutoLoginFailed.value = false
                            _isLoginSuccess.emit(ApiState.Failure(apiResponse?.error ?: app.getString(R.string.something_went_wrong)))
                        })

            _loading.emit(ApiState.Empty)
        }
    }

    private fun storeDataInDataStore(
            password: String,
            loginData: GetLoginResponse?,
            token: String
    ) {
        dataStore.saveString(
                PreferenceStore.USER_NAME,
                loginData?.username.orEmpty()
        )
        dataStore.saveString(
                PreferenceStore.PASSWORD,
                password
        )
        dataStore.saveString(
                PreferenceStore.TOKEN,
                token
        )
        dataStore.saveString(
                PreferenceStore.MANDAL,
                loginData?.mandal.orEmpty()
        )
        dataStore.saveInt(
                PreferenceStore.DISTRICT,
                loginData?.district ?: -1
        )
        dataStore.saveString(
                PreferenceStore.NAME,
                loginData?.name.orEmpty()
        )
        dataStore.saveString(
                PreferenceStore.PHC,
                loginData?.phc.orEmpty()
        )
        dataStore.saveString(
                PreferenceStore.PSW_STATUS,
                loginData?.psw_status.orEmpty()
        )
        dataStore.saveString(
                PreferenceStore.SEC_CODE,
                loginData?.sec_code.orEmpty()
        )
        dataStore.saveInt(
                PreferenceStore.USER_LEVEL,
                loginData?.userlevel ?: -1
        )
    }

    @SuppressLint("HardwareIds")
    private fun setGlobalVariables(
            loginData: GetLoginResponse?,
            token: String
    ) {
        ApiConstants.authKey = token
        ApiConstants.username = loginData?.username.orEmpty()
        ApiConstants.ver = app.getVersionName()
        ApiConstants.androidId = Settings.Secure.getString(
                app.contentResolver,
                Settings.Secure.ANDROID_ID
        )
        ApiConstants.name = loginData?.name.orEmpty()
        ApiConstants.userLevel = loginData?.userlevel?:0
        ApiConstants.appName = if ((loginData?.userlevel ?: 0) == 1) {
            app.getString(R.string.e_asha)
        } else if ((loginData?.userlevel ?: 0) == 2) {
            app.getString(R.string.anm)
        } else if ((loginData?.userlevel ?: 0) == 3) {
            app.getString(R.string.cho)
        } else if ((loginData?.userlevel ?: 0) == 4) {
            app.getString(R.string.mo)
        } else if ((loginData?.userlevel ?: 0) == 5) {
            app.getString(R.string.fdp)
        } else {
            app.getString(R.string.app_name)
        }
    }


    fun setEmptyToStates() {
        viewModelScope.launch {
            _isLoginSuccess.emit(ApiState.Empty)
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