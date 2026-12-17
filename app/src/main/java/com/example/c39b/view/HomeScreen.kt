package com.example.c39b.view

import android.app.Activity
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.c39b.repo.ProductRepoImpl
import com.example.c39b.viewmodel.ProductViewModel

@Composable
fun HomeScreen() {
    var viewmodel = remember { ProductViewModel(ProductRepoImpl()) }

    LaunchedEffect(Unit) {
        viewmodel.getAllProduct()
    }
    //observeAsState -> comes from live data dependency
    val products = viewmodel.allProducts.observeAsState(initial = emptyList())
    val loading = viewmodel.loading.observeAsState(initial = false)

    val context = LocalContext.current
    val activity = context as Activity

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(products.value!!.size) { i ->
            Card(
                modifier = Modifier.padding(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(4f)
                    ) {
                        Text(products.value!![i].name)
                        Text(products.value!![i].price)
                        Text(products.value!![i].desc)

                    }
                    Column(
                        modifier = Modifier.weight(1f)

                    ) {
                        IconButton(onClick = {
                            val intent = Intent(context, AddProductActivity::class.java)
                            intent.putExtra("productId",products.value!![i].id)
                            activity.startActivity(intent)
                        }) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = null,
                                tint = Color.Green
                            )
                        }


                        IconButton(onClick = {
                            viewmodel.deleteProduct(products.value!![i].id){
                                success,message->
                                if(success){
                                    //toast
                                }else{
                                    //toast
                                }
                            }
                        }) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = null,
                                tint = Color.Red,

                                )
                        }

                    }
                }
            }
        }
    }
}