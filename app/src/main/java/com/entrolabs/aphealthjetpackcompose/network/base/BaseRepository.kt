package com.entrolabs.aphealthjetpackcompose.network.base


import android.content.Context
import android.provider.Settings
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.login.model.TokenBody
import com.entrolabs.aphealthjetpackcompose.network.ApiResponse
import com.entrolabs.aphealthjetpackcompose.network.Error
import com.entrolabs.aphealthjetpackcompose.network.ErrorType
import com.entrolabs.aphealthjetpackcompose.network.Resource
import com.entrolabs.aphealthjetpackcompose.network.RestApi
import com.entrolabs.aphealthjetpackcompose.utils.getVersionName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.HttpException
import retrofit2.Response
import timber.log.Timber
import java.io.IOException
import java.io.InterruptedIOException
import java.net.ConnectException
import java.net.SocketException
import java.net.SocketTimeoutException

/**
 * Function that executes the given function on Dispatchers.IO context and switch to Dispatchers.Main context when an error occurs
 * @param callFunction is the function that is returning the wanted object. It must be a suspend function. Eg:
 * override suspend fun loginUser(body: LoginUserBody, emitter: RemoteErrorEmitter): LoginUserResponse? = safeApiCall( { authApi.loginUser(body)} , emitter)
 * @param emitter is the interface that handles the error messages. The error messages must be displayed on the MainThread, or else they would throw an Exception.
 */

fun isRequestSuccess(receivedData: ApiResponse<*>?): Boolean {
    if (receivedData?.result.equals("failed", true) && receivedData?.error.equals("Invalid or token expired", true)) {
        return false
    } else if (receivedData?.result.equals("failed", true) && receivedData?.error.equals("No key generated for user", true)) {
        return false
    } else if (receivedData?.result.equals("failed", true) && receivedData?.error.equals("Username not sent", true)) {
        return false
    }
    return true
}


@Suppress("UNCHECKED_CAST")
suspend inline fun <T> safeApiCall(dataStore: PreferenceStore, api: RestApi, app: Context, isFromLogin: Boolean = false, crossinline callFunction: suspend () -> Response<T>): Resource<T?> {
    try {
        val response = withContext(Dispatchers.IO) {
            callFunction.invoke()
        }
        Timber.tag("Is response is success").e(response.isSuccessful.toString())
        return (if (response.isSuccessful) {
            var res = Resource.Success(response.body() as T)
            if (isFromLogin.not() && isRequestSuccess(response.body() as ApiResponse<*>?).not()) {
                return if (getUpdatedToken(dataStore, app, api)) {
                    safeApiCall(callFunction, true)
                } else {
                    Resource.UnAuthorised(null, ErrorType.SESSION_EXPIRED, "")
                }
            }
            res
        } else {
            Timber.tag("network error").e(response.message())
            Resource.Error(response.body(), ErrorType.UNKNOWN, response.message()
                ?: "Some Exception Occurred")
        }) as Resource<T?>

    } catch (e: Exception) {
        e.printStackTrace()
        when (e) {
            is HttpException -> {
                return if (e.code() == Error.Companion.UN_AUTHORISED_ERROR) {
                    val error = Error().apply {
                        message = Error.Companion.SESSION_EXPIRE
                    }
                    Resource.UnAuthorised(null, ErrorType.SESSION_EXPIRED, "")

                } else {
                    val body = e.response()?.errorBody()
                    Resource.Error(null, ErrorType.UNKNOWN, "")
                }
            }

            is SocketTimeoutException -> {
                return Resource.Error(null, ErrorType.TIMEOUT, "")
            }

            is IOException -> {
                return Resource.Error(null, ErrorType.NETWORK, "")
            }

            is ConnectException -> {
                return Resource.Error(null, ErrorType.SERVER_ERROR, "")
            }

            is ClassCastException -> {
                return Resource.Error(null, ErrorType.CLASS_CAST_EXCEPTION, "")
            }

            else -> {
                return Resource.Error(null, ErrorType.UNKNOWN, "")
            }
        }
    }
}

@Suppress("UNCHECKED_CAST")
suspend inline fun <T> safeApiCall(crossinline callFunction: suspend () -> Response<T>, recallApi: Boolean): Resource<T?> {
    try {
        val myObject = withContext(Dispatchers.IO) {
            callFunction.invoke()
        }
        Timber.tag("Is response is success").e(myObject.isSuccessful.toString())
        return if (myObject.isSuccessful) {
            Resource.Success(myObject.body() as T)
        } else {
            Resource.Error(myObject.body(), ErrorType.UNKNOWN, myObject.message()
                ?: "Some Exception Occurred")
        }

    } catch (e: Exception) {
        e.printStackTrace()
        when (e) {
            is HttpException -> {
                return if (e.code() == Error.Companion.UN_AUTHORISED_ERROR) {
                    val error = Error().apply {
                        message = Error.Companion.SESSION_EXPIRE
                    }
                    Resource.UnAuthorised(null, ErrorType.SESSION_EXPIRED, "")

                } else {
                    val body = e.response()?.errorBody()
                    Resource.Error(null, ErrorType.UNKNOWN, "")
                }
            }

            is SocketTimeoutException -> {
                return Resource.Error(null, ErrorType.TIMEOUT, "")
            }

            is IOException -> {
                return Resource.Error(null, ErrorType.NETWORK, "")
            }

            is ConnectException -> {
                return Resource.Error(null, ErrorType.SERVER_ERROR, "")
            }

            is ClassCastException -> {
                return Resource.Error(null, ErrorType.CLASS_CAST_EXCEPTION, "")
            }

            else -> {
                return Resource.Error(null, ErrorType.UNKNOWN, "")
            }
        }
    }
}


@Suppress("UNCHECKED_CAST")
suspend inline fun <T> safeMultiApiCalls(crossinline callFunction: suspend () -> List<Response<T>?>): List<Resource<T>> {
    try {
        val responseList: List<Response<T>?> = withContext(Dispatchers.IO) {
            callFunction.invoke()
        }

        val resourceList = ArrayList<Resource<T>>()
        responseList.map { response ->
            if (response?.isSuccessful == true && response.body() != null) {
                resourceList.add(Resource.Success(response.body() as T))
            } else {
                resourceList.add(Resource.Error(null, ErrorType.UNKNOWN))
            }
        }

        return resourceList
    } catch (e: Exception) {
        e.printStackTrace()
        when (e) {
            is HttpException -> {
                if (e.code() == Error.Companion.UN_AUTHORISED_ERROR) {
                    val error = Error().apply {
                        message = Error.Companion.SESSION_EXPIRE
                    }
                    Resource.UnAuthorised(null, ErrorType.SESSION_EXPIRED, "")

                } else {
                    val body = e.response()?.errorBody()
                    Resource.Error(null, ErrorType.UNKNOWN, "")
                }
            }

            is SocketTimeoutException -> {
                Resource.Error(null, ErrorType.TIMEOUT, "")
            }

            is IOException -> {
                Resource.Error(null, ErrorType.NETWORK, "")
            }

            is ClassCastException -> {
                Resource.Error(null, ErrorType.CLASS_CAST_EXCEPTION, "")
            }

            else -> {
                Resource.Error(null, ErrorType.UNKNOWN, "")
            }
        }
        return listOf()
    }
}


fun <T> callApi(res: Call<T>, onSuccess: (Response<T>) -> Unit, onFailure: (String) -> Unit) {
    res.enqueue(object : Callback<T> {
        override fun onResponse(call: Call<T>, response: Response<T>) {
            if (response.isSuccessful) {
                onSuccess.invoke(response)
            } else {
                onSuccess.invoke(response)
            }
        }

        override fun onFailure(call: Call<T>, t: Throwable) {
            t.printStackTrace()
            when (t) {
                is ConnectException -> {
                    onFailure.invoke("Response Failed")
                }

                is SocketException -> {
                    onFailure.invoke("Bad Connection SocketException")
                }

                is InterruptedIOException -> {
                    onFailure.invoke("InterruptedIOException")
                }

                is Exception -> {
                    onFailure.invoke("Server Exception Occurred")
                }

                else -> {
                    onFailure.invoke("Unknown Exception")
                }
            }
        }
    })
}

fun <T> callApi(res: Call<T>, onSuccess: (Response<T>) -> Unit, onFailure: (String) -> Unit, saveEMRViewsLog: suspend () -> Unit) {
    res.enqueue(object : Callback<T> {
        override fun onResponse(call: Call<T>, response: Response<T>) {
            if (response.isSuccessful) {
                onSuccess.invoke(response)
                CoroutineScope(Dispatchers.IO).launch {
                    saveEMRViewsLog.invoke()
                }
            } else {
                onSuccess.invoke(response)
            }
        }

        override fun onFailure(call: Call<T>, t: Throwable) {
            t.printStackTrace()
            when (t) {
                is ConnectException -> {
                    onFailure.invoke("Response Failed")
                }

                is SocketException -> {
                    onFailure.invoke("Bad Connection SocketException")
                }

                is InterruptedIOException -> {
                    onFailure.invoke("InterruptedIOException")
                }

                is Exception -> {
                    onFailure.invoke("Server Exception Occurred")
                }

                else -> {
                    onFailure.invoke("Unknown Exception")
                }
            }
        }
    })
}


suspend fun getUpdatedToken(dataStore: PreferenceStore, app: Context, api: RestApi): Boolean {
    var isValid = false
    var userName = runBlocking {
        dataStore.getSuspendString(PreferenceStore.USER_NAME)
    }

    var token = runBlocking {
        dataStore.getSuspendString(PreferenceStore.TOKEN)
    }

    val tokenBody = TokenBody(getToken = "true", username = userName)

    var authTokenResponse = api.getToken(app.getVersionName(), Settings.Secure.getString(app.contentResolver, Settings.Secure.ANDROID_ID), token, tokenBody).body()

    if (authTokenResponse != null) {
        if (authTokenResponse.token.isNullOrBlank().not()) {
            storeLoginData(dataStore, authTokenResponse.token)
            isValid = true
        } else {
            isValid = false
        }
    } else {
        isValid = false
    }

    return isValid
}

private fun storeLoginData(dataStore: PreferenceStore, token: String) {
    dataStore.saveString(PreferenceStore.TOKEN, token)
}
