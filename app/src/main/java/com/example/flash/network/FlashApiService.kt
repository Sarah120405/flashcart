package com.example.flash.network

import com.example.flash.ui.data.InternetItem
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val Base_Url = "http://10.0.2.2:3000/"

private var retrofit = Retrofit.Builder()
    .addConverterFactory(
        Json.asConverterFactory(
            contentType = "application/json".toMediaType()
        )
    )
    .baseUrl(Base_Url)
    .build()

interface FlashApiService{
    @GET("api/items")
    suspend fun getItems() : List<InternetItem>
}
object FlashApi{
    val retrofitService: FlashApiService by lazy {
        retrofit.create(
            FlashApiService :: class.java
        )
    }
}
