package com.learning.data.datasource.remote.image

import kotlinx.serialization.Serializable

@Serializable
data class MangaImage(
    val id: String,
    val imageUrl: String
)