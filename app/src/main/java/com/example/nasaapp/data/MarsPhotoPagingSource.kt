package com.example.nasaapp.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.nasaapp.model.Photo
import com.example.nasaapp.repository.MarsPhotoPagedListRepository

class MarsPhotoPagingSource : PagingSource<Int, Photo>() {
    private val repository = MarsPhotoPagedListRepository()

    override fun getRefreshKey(state: PagingState<Int, Photo>): Int? = FIRST_PAGE

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Photo> {
        val page = params.key ?: FIRST_PAGE
        return kotlin.runCatching {
            repository.getMarsListPhoto(page)
        }.fold(
            onSuccess = {
                LoadResult.Page(
                    data = it.photos,
                    prevKey = null,
                    nextKey = if (it.photos.isEmpty()) null else page + 1
                )
            },
            onFailure = {
                LoadResult.Error(it)
            }
        )
    }

    private companion object {
        private const val FIRST_PAGE = 1
    }
}