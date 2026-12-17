package com.example.c39b.model

import com.google.firebase.database.PropertyName

data class ProductModel(
    var id : String = "",
    var pName : String = "",
    var pPrice : String = "",
    var PDesc : String = "",
){
    fun toMap() : Map<String,Any?>{
        return mapOf(
            "pName" to pName,
            "pPrice" to pPrice,
            "PDesc" to PDesc,
        )
    }


}
