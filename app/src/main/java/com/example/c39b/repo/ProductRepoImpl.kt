package com.example.c39b.repo

import android.util.Log
import com.example.c39b.model.ProductModel
import com.example.c39b.model.UserModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProductRepoImpl : ProductRepo {
    val database: FirebaseDatabase = FirebaseDatabase.getInstance()

    val ref: DatabaseReference =
        database.getReference("products");

    override fun addProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        var newId = ref.push().key.toString();
        model.id = newId;
        ref.child(newId).setValue(model)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(true, "product added successfully")
                } else {
                    callback(false, "${it.exception}")
                }
            }
    }

    override fun editProduct(
        productId: String,
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(productId).updateChildren(model.toMap())
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(true, "product added successfully")
                } else {
                    callback(false, "${it.exception}")
                }
            }
    }

    override fun deleteProduct(
        productId: String,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(productId).removeValue()
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    Log.e("checkpoint","fetchedsss")
                    callback(true, "product deleted successfully")
                } else {
                    callback(false, "${it.exception}")
                }
            }
    }

    override fun getProductById(
        id: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    ) {
        ref.child(id).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val product = snapshot.getValue(ProductModel::class.java)
//                    users.let {
//                        callback(true, "data fetched", it)
//                    }

                    if (product != null) {
                        callback(true, "data fetched", product)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun getAllProduct(callback: (Boolean, String, List<ProductModel>?) -> Unit) {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    var _allProduct = mutableListOf<ProductModel>()

                    for (data in snapshot.children) {
                        val products = data.getValue(ProductModel::class.java)

                        if (products != null) {
                            Log.e("checkpoint","${products.id}")
                            Log.e("checkpoint","${products.PDesc}")
                            Log.e("checkpoint","${products.pName}")
                            Log.e("checkpoint","${products.pPrice}")

                            _allProduct.add(products)
                        }
                    }
                    callback(true, "fetcged", _allProduct)

                } else {
                    Log.e("checkpoint","inside else")
                    callback(false, "unable to fetch", emptyList())
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("checkpoint","${error.message}")

                callback(false, error.message, null)
            }
        })
    }

}