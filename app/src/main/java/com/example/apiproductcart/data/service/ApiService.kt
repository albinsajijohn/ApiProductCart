package com.example.apiproductcart.data.service

import com.example.apiproductcart.data.model.ProductsList
import retrofit2.http.GET


interface ApiService {
    @GET("products")
    suspend fun getProducts(): ProductsList
}