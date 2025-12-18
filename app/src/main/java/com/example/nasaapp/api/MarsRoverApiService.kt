package com.example.nasaapp.api

import com.example.nasaapp.model.MarsRoverPhotos
import retrofit2.http.GET
import retrofit2.http.Query

private const val API_KEY = "put_key_here"
private const val EARTH_DATE = "2023-12-12"
private const val CAMERA = "NAVCAM"

interface MarsRoverApiService {
    @GET("rovers/curiosity/photos")
    suspend fun getMarsPhotos(
        @Query("earth_date") earthDate: String = EARTH_DATE,
        @Query("api_key") apiKey: String = API_KEY,
        @Query("camera") camera: String = CAMERA,
        @Query("page") page: Int
    ): MarsRoverPhotos
}