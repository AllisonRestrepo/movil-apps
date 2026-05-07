package com.unilibre.noticias_app_raul

class NewsRepository(private val apiService: ApiService) {
    suspend fun getArticles(): List<Article> {
        return apiService.getArticles().results
    }
}
