package com.entrolabs.aphealthjetpackcompose.network

import com.entrolabs.aphealthjetpackcompose.login.model.TokenBody
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

/**
 * Created by Chakri on 18,February,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
interface RestApi {
    /***********************Login Started*********************/
    @POST("mobile.php")
    suspend fun getToken(@Header("ver") ver: String,
                         @Header("androidId") androidId: String,
                         @Header("Auth-Key") authKey: String,
                         @Body tokenBody: TokenBody): Response<ApiResponse<List<String>>>


    /***********************Login Ended*********************/

    @Multipart
    @POST("mobile.php?uploadFileNew=1")
    suspend fun uploadFile(
        @Part filePart: MultipartBody.Part,
        @Part("filename") filename: RequestBody,
        @Part("module") module: RequestBody,
        @Part("username") username: RequestBody,
        @Part("uploadFileNew") uploadFileNew: RequestBody
    )
}