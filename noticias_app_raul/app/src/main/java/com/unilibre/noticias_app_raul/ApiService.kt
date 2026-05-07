package com.unilibre.noticias_app_raul

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("v4/articles")
    suspend fun getArticles(): NewsResponse

    companion object {
        private const val BASE_URL = "https://api.spaceflightnewsapi.net/"

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
