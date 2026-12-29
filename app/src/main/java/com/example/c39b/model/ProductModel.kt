package com.example.c39b.model

import com.google.firebase.database.PropertyName

data class ProductModel(
    var id : String = "",
    var name : String = "",
    var price : String = "",
    var desc : String = "",
    var image : String = "",
){
    fun toMap() : Map<String,Any?>{
        return mapOf(
            "name" to name,
            "price" to price,
            "desc" to desc,
        )
    }


}
