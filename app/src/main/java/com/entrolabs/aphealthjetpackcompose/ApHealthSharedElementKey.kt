package com.entrolabs.aphealthjetpackcompose

data class ApHealthSharedElementKey(
        val id: Long,
        val origin: String,
        val type: ApHealthSharedElementType
)

enum class ApHealthSharedElementType {
    Bounds,
    Image,
    Title,
    Tagline,
    Background
}

object FilterSharedElementKey
