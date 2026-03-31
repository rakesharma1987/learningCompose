package com.rakesh.upskillcompose.interfaces

import com.rakesh.upskillcompose.response.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiEndPoints  {
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int
    ): ProductResponse
}