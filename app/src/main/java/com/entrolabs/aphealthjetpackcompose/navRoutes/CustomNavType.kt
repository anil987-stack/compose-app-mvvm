package com.entrolabs.aphealthjetpackcompose.navRoutes

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.SampleDataTransferClass
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object CustomNavType {
    val SampleDataType = object : NavType<SampleDataTransferClass>(isNullableAllowed = false) {

        override fun get(bundle: Bundle, key: String): SampleDataTransferClass? {
            return bundle.getString(key)?.let {
                Json.decodeFromString(SampleDataTransferClass.serializer(), it)
            }
        }

        override fun parseValue(value: String): SampleDataTransferClass {
            return Json.decodeFromString(SampleDataTransferClass.serializer(), value)
        }

        override fun serializeAsValue(value: SampleDataTransferClass): String {
            return Uri.encode(Json.encodeToString(value))
        }

        override fun put(bundle: Bundle, key: String, value: SampleDataTransferClass) {
            bundle.putString(key, Json.encodeToString(SampleDataTransferClass.serializer(), value))
        }
    }
}