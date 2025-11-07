package com.entrolabs.aphealthjetpackcompose.utils

import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator

/**
 * Created by Chakri on 22,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
fun Context.isNetworkAvailable(): Boolean {
    var result = false
    val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager?
    cm?.run {
        cm.getNetworkCapabilities(cm.activeNetwork)?.run {
            result = when {
                hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                else -> false
            }
        }
    }
    return result
}



/**
 * to simplify getPackageInfo call
 */
fun Context.getVersionName(): String {
    return try {
        val packageInfo: PackageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            this.packageManager.getPackageInfo(this.packageName, PackageManager.PackageInfoFlags.of(0))
        } else {
            this.packageManager.getPackageInfo(this.packageName, 0)
        }
        packageInfo.versionName.orEmpty()
    } catch (e: PackageManager.NameNotFoundException) {
        "Unknown"
    }
}

@SuppressLint("MissingPermission")
fun Context.vibrateDevice() {
    val vibrator = getSystemService(Vibrator::class.java)
    val timings: LongArray = longArrayOf(40, 40, 40, 40, 40, 30, 20, 10)
    val amplitudes: IntArray = intArrayOf(60, 100, 140, 180, 200, 150, 100, 50)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
    }else {
        vibrator.vibrate(timings, -1)
    }
}