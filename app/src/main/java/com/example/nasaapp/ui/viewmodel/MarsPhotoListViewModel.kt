package com.example.nasaapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.nasaapp.data.MarsPhotoPagingSource
import com.example.nasaapp.model.Photo
import kotlinx.coroutines.flow.Flow

class MarsPhotoListViewModel : ViewModel() {

    val pagedPhotos: Flow<PagingData<Photo>> = Pager(
        config = PagingConfig(pageSize = 25),
        pagingSourceFactory = { MarsPhotoPagingSource() }
    ).flow.cachedIn(viewModelScope)
}