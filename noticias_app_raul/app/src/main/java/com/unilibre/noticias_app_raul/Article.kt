package com.unilibre.noticias_app_raul

import com.google.gson.annotations.SerializedName

data class Article(
    val id: Int,
    val title: String,
    val url: String,
    @SerializedName("image_url")
    val imageUrl: String,
    val summary: String,
    @SerializedName("published_at")
    val publishedAt: String
)

data class NewsResponse(
    val results: List<Article>
)
