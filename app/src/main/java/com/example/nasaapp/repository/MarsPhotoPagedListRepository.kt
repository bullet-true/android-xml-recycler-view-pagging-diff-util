package com.example.nasaapp.repository

import com.example.nasaapp.api.RetrofitInstance
import com.example.nasaapp.model.MarsRoverPhotos

class MarsPhotoPagedListRepository {
    suspend fun getMarsListPhoto(page: Int): MarsRoverPhotos {
        return RetrofitInstance.searchMarsPhoto.getMarsPhotos(page = page)
    }
}