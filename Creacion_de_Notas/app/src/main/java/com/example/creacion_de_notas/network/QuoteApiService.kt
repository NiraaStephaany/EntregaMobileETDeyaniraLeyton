package com.example.creacion_de_notas.network

import retrofit2.Response
import retrofit2.http.GET

data class Quote(
    val content: String,
    val author: String
)

interface QuoteApiService {
    @GET("random")
    suspend fun getRandomQuote(): Response<Quote>
}