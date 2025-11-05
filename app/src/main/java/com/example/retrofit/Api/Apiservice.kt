package com.example.retrofit.Api

import com.example.retrofit.Data.DataModel
import retrofit2.Call
import retrofit2.http.GET

interface Apiservice {

    @GET("products")
    suspend fun getproductdata(): List<DataModel>
}