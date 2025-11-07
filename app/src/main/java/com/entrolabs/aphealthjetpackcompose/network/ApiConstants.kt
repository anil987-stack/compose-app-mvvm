package com.entrolabs.aphealthjetpackcompose.network

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object ApiConstants {
    const val BASE_URL: String = "https://apchfw.ap.gov.in:4059/"
//    const val BASE_URL: String = "http://apchfw.ap.gov.in:4059/"

    var ver = ""
    var androidId = ""
    var authKey = ""
    var username = ""
    var name = ""
    var appName = ""
    var userLevel = 0


}

private fun isRequestSuccess(receivedData: ApiResponse<*>?): Boolean {
    return receivedData?.result.equals(
            "success",
            true
    )
}

enum class ResponseResult {
    Success,
    ResultDataFailure,
    ServiceCallFailure,
    SomethingWentWrong
}

fun <T, S> isRequestCallSuccess(
        res: T?,
        success: (S) -> Unit,
        failure: (S?, ResponseResult) -> Unit
) {
    val resData = res as? Resource<T>
    if (res is Resource.Success<*> && isRequestSuccess(res.data as ApiResponse<*>?)) {
        if (resData != null) {
            success(resData.data as S)
        } else {
            failure(
                    resData?.data as? S,
                    ResponseResult.ResultDataFailure
            )
        }
    } else if (res is Resource.Success<*> && !isRequestSuccess(res.data as ApiResponse<*>?)) {
        failure(
                resData?.data as? S,
                ResponseResult.ResultDataFailure
        )
    } else if (res !is Resource.Success<*>) {
        failure(
                resData?.data as? S,
                ResponseResult.ServiceCallFailure
        )
    } else {
        failure(
                resData?.data as? S,
                ResponseResult.SomethingWentWrong
        )
    }
}

fun <T> Resource<T>.isRequestCallSuccess(
        success: (T) -> Unit,
        failure: (T?, ResponseResult) -> Unit
) {
    val resData = this as? Resource<T>
    if (this is Resource.Success<*> && isRequestSuccess(this.data as ApiResponse<*>?)) {
        if (resData != null) {
            success(resData.data as T)
        } else {
            failure(
                    resData?.data,
                    ResponseResult.ResultDataFailure
            )
        }
    } else if (this is Resource.Success<*> && !isRequestSuccess(this.data as ApiResponse<*>?)) {

        failure(
                resData?.data,
                ResponseResult.ResultDataFailure
        )
    } else if (this !is Resource.Success<*>) {
        failure(
                resData?.data,
                ResponseResult.ServiceCallFailure
        )
    } else {
        failure(
                resData?.data,
                ResponseResult.SomethingWentWrong
        )
    }
}

suspend fun <T> Resource<T>?.isSuspendRequestCallSuccess(
        success: suspend (T) -> Unit = {},
        failure: suspend (T?, ResponseResult) -> Unit = { response, result -> },
        unAuthorised: suspend (T) -> Unit = {}
) {
    val resData = this as? Resource<T>

    if (this is Resource.UnAuthorised<*>) {
        unAuthorised(resData?.data as T)
        return
    }

    if (this is Resource.Success<*> && isRequestSuccess(this.data as ApiResponse<*>?)) {
        if (resData != null) {
            success(resData.data as T)
        } else {
            failure(
                    resData?.data,
                    ResponseResult.ResultDataFailure
            )
        }
    } else if (this is Resource.Success<*> && !isRequestSuccess(this.data as ApiResponse<*>?)) {
        failure(
                resData?.data,
                ResponseResult.ResultDataFailure
        )
    } else if (this !is Resource.Success<*>) {
        failure(
                resData?.data,
                ResponseResult.ServiceCallFailure
        )
    } else {
        failure(
                resData?.data,
                ResponseResult.SomethingWentWrong
        )
    }
}

private fun getIOScope(exec: suspend () -> Unit) {
    CoroutineScope(Dispatchers.IO).launch {
        exec()
    }
}


fun <T> isRequestCallSuccess(res: T?): Boolean {
    val resData = res as? Resource<T> ?: return false
    return (res is Resource.Success<*> && isRequestSuccess(res.data as ApiResponse<*>?))
}

data class ApiResponse<T>(
        val `data`: T? = null,
        val error: String? = null,
        val result: String? = null,
        val token: String? = null
)