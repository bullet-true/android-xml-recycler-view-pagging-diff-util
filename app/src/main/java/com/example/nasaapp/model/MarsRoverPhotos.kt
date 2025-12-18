package com.example.nasaapp.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarsRoverPhotos(
    @Json(name = "photos") val photos: List<Photo>
)