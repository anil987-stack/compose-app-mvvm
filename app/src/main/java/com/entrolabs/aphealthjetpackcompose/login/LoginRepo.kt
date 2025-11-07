package com.entrolabs.aphealthjetpackcompose.login

import android.app.Application
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.login.model.LoginBody
import com.entrolabs.aphealthjetpackcompose.network.RestApi
import com.entrolabs.aphealthjetpackcompose.network.base.safeApiCall
import javax.inject.Inject

/**
 * Created by Chakri on 03,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
class LoginRepo @Inject constructor(
    private val app: Application,
    private val dataStore: PreferenceStore,
    private val api: LoginApiServices,
    private val resApi: RestApi
) {
    suspend fun getLoginData(loginBody: LoginBody) = safeApiCall(dataStore, resApi, app, true) {
        api.getLoginDetails(loginBody)
    }
}