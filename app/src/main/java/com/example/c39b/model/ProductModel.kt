package com.example.c39b.model

data class ProductModel(
    var id : String = "",
    val pName : String = "",
    val pPrice : String = "",
    val PDesc : String = "",
){
    fun toMap() : Map<String,Any?>{
        return mapOf(
            "pName" to pName,
            "pPrice" to pPrice,
            "PDesc" to PDesc,
        )
    }


}
