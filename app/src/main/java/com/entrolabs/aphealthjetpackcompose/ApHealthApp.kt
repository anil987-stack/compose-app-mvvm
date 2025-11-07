package com.entrolabs.aphealthjetpackcompose

import android.app.Application
import android.provider.Settings
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.entrolabs.aphealthjetpackcompose.utils.getVersionName
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@HiltAndroidApp
class ApHealthApp: Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        ApiConstants.ver = getVersionName()
        ApiConstants.androidId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
    }
}