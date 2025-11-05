package com.example.retrofit.Api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Apiclient {

    val retrofit = Retrofit.Builder()
        .baseUrl("https://api.escuelajs.co/api/v1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = Apiclient.retrofit.create(Apiservice::class.java)
}

