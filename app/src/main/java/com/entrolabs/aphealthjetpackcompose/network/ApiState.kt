package com.entrolabs.aphealthjetpackcompose.network

/**
 * Created by Chakri on 22,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

sealed class ApiState{
    /**
     * Loading
     */
    object Loading : ApiState()

    /**
     * Failure response
     */
    class Failure(val errorMessage: String) : ApiState()

    /**
     * success response with body
     */
    class Success<T>(val data: T) : ApiState()

    /**
     * Empty response
     */
    object Empty : ApiState()
}
