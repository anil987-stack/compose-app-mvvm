package com.entrolabs.aphealthjetpackcompose.login

import com.entrolabs.aphealthjetpackcompose.login.model.GetLoginResponse
import com.entrolabs.aphealthjetpackcompose.login.model.LoginBody
import com.entrolabs.aphealthjetpackcompose.login.model.TokenBody
import com.entrolabs.aphealthjetpackcompose.network.ApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * Created by Chakri on 25,March,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

interface LoginApiServices {
    @POST("Mobile-New.php")
    suspend fun getLoginDetails(@Body loginBody: LoginBody): Response<ApiResponse<List<GetLoginResponse>>>

    @POST("Mobile-New.php")
    suspend fun getToken(@Body tokenBody: TokenBody): Response<ApiResponse<List<String>>>
}