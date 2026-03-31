package com.rakesh.upskillcompose.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.rakesh.upskillcompose.viewModel.ProductViewModel

@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = hiltViewModel()
) {

    val products = viewModel.products.collectAsLazyPagingItems()

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(products.itemCount) { index ->
            val product = products[index]

            product?.let {
                ProductItem(it)
            }
        }

        // Loading & Error states
        products.apply {
            when {
                loadState.append is LoadState.Loading -> {
                    item { Text("Loading more...") }
                }
                loadState.append is LoadState.Error -> {
                    item { Text("Error loading data") }
                }
            }
        }
    }
}