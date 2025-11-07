package com.entrolabs.aphealthjetpackcompose.anm.ncdCd

import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdCountsBody
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdCountsResponse
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdStatusBody
import com.entrolabs.aphealthjetpackcompose.network.ApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Url

/**
 * Created by Chakri on 14,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
interface NcdCdApiServices {
    @POST()
    suspend fun <T> getNcdCdStatus(
            @Url url: String,
            @Body ncdCdStatusBody: NcdCdStatusBody
    ): Response<ApiResponse<T>>

    @POST()
    suspend fun getNcdCdCounts(
            @Url url: String,
            @Body countsBody: NcdCdCountsBody
    ): Response<ApiResponse<NcdCdCountsResponse>>
}