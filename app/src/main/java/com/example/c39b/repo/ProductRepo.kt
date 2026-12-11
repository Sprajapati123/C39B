package com.example.c39b.repo

import com.example.c39b.model.ProductModel
import com.example.c39b.model.UserModel

interface ProductRepo {
//    {
//     "success":false/true,
//     "message":"user updated",

//    }


    //database
    fun addProduct(
        id: String, model: ProductModel,
        callback: (Boolean, String) -> Unit
    )

    fun editProduct(
        productId: String, model: ProductModel,
        callback: (Boolean, String) -> Unit
    )
    fun deleteProduct(productId: String,
                   callback: (Boolean, String) -> Unit)
    fun getProductById(
        id: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    )
    fun getAllProduct(callback: (Boolean,
                              String,List<ProductModel>?) -> Unit)

}