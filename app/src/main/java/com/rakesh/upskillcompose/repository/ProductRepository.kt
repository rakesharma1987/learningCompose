package com.rakesh.upskillcompose.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.rakesh.upskillcompose.interfaces.ApiEndPoints
import com.rakesh.upskillcompose.pagingSource.ProductPagingSource
import jakarta.inject.Inject

class ProductRepository @Inject constructor(
    private val api: ApiEndPoints
) {

    fun getProducts() = Pager(
        config = PagingConfig(
            pageSize = 10
        ),
        pagingSourceFactory = {
            ProductPagingSource(api)
        }
    ).flow
}