package com.example.cinefacil.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object RetrofitHelper {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.sampleapis.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val filmeApi: FilmeApi =
        retrofit.create(FilmeApi::class.java)
}
