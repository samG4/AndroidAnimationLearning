package com.learning.data.datasource.remote.image

import kotlinx.serialization.Serializable

@Serializable
data class MangaImage(
    val id: String,
    val image: String,
    val score: Double,
    val popularity: Long,
    val title: String,
    val publishedChapterDate: Long,
    val category: String
) {
    var aspectRatio = 1f
}