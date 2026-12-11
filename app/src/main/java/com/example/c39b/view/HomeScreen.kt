package com.example.c39b.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.c39b.repo.ProductRepoImpl
import com.example.c39b.viewmodel.ProductViewModel

@Composable
fun HomeScreen(){
    var viewmodel = remember { ProductViewModel(ProductRepoImpl()) }

    LaunchedEffect(Unit) {
        viewmodel.getAllProduct()
    }
    //observeAsState -> comes from live data dependency
    val products = viewmodel.allProducts.observeAsState(initial = emptyList())
    val loading = viewmodel.loading.observeAsState(initial = false)


    Column(modifier = Modifier.fillMaxSize()) {

    }
}