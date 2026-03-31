package com.rakesh.upskillcompose.pagingSource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.rakesh.upskillcompose.interfaces.ApiEndPoints
import com.rakesh.upskillcompose.model.Product

class ProductPagingSource(
    private val api: ApiEndPoints
) : PagingSource<Int, Product>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        return try {
            val skip = params.key ?: 0
            val response = api.getProducts(
                limit = params.loadSize,
                skip = skip
            )

            LoadResult.Page(
                data = response.products,
                prevKey = if (skip == 0) null else skip - params.loadSize,
                nextKey = if (response.products.isEmpty()) null else skip + params.loadSize
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition
    }
}