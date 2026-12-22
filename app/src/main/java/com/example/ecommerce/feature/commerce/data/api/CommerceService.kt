package com.example.ecommerce.feature.commerce.data.api

import com.example.ecommerce.feature.commerce.data.model.categories.CategoriesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommerceService {

    @GET("/api/v1/categories")
    suspend fun getCategories() : CategoriesResponse

    @GET("/api/v1/brands")
    suspend fun getBrands(): CategoriesResponse

}