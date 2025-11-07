package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model

data class NcdCdCountsResponse(
    val completed_hh: String? = null,
    val completed_pop: String? = null,
    val pending_hh: String? = null,
    val pending_pop: String? = null,
    val total_hh: String? = null,
    val total_pop: String? = null
)