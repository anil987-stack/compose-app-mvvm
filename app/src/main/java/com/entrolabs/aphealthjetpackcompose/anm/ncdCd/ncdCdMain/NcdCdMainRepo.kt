package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ncdCdMain

import android.app.Application
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.NcdCdApiServices
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdCountsBody
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdStatusBody
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.login.model.LoginBody
import com.entrolabs.aphealthjetpackcompose.network.RestApi
import com.entrolabs.aphealthjetpackcompose.network.base.safeApiCall
import javax.inject.Inject

/**
 * Created by Chakri on 14,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
class NcdCdMainRepo @Inject constructor(
        private val app: Application,
        private val dataStore: PreferenceStore,
        private val ncdCdApiServices: NcdCdApiServices,
        private val resApi: RestApi
) {
    suspend fun <T> getNcdCdStatus(ncdCdStatusBody: NcdCdStatusBody) = safeApiCall(
            dataStore,
            resApi,
            app
    ) {
        ncdCdApiServices.getNcdCdStatus<T>(
                url = "https://apchfw.ap.gov.in:4059/ncdcd/anm/apchfw/mobile.php",
                ncdCdStatusBody = ncdCdStatusBody
        )
    }

    suspend fun getCountsData(countsBody: NcdCdCountsBody) = safeApiCall(
            dataStore,
            resApi,
            app
    ) {
        ncdCdApiServices.getNcdCdCounts(
                url = "https://apchfw.ap.gov.in:4059/ncdcd/anm/apchfw/mobile.php",
                countsBody = countsBody
        )
    }
}