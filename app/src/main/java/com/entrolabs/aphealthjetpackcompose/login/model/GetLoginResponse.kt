package com.entrolabs.aphealthjetpackcompose.login.model

data class GetLoginResponse(
    val district: Int? = null,
    val mandal: String? = null,
    val name: String? = null,
    val phc: String? = null,
    val psw_status: String? = null,
    val sec_code: String? = null,
    val userlevel: Int? = null,
    val username: String? = null
)