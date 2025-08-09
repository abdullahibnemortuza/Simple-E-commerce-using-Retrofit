package com.example.restapiproject.api

import com.example.restapiproject.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}