package com.example.c39b.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c39b.model.ProductModel
import com.example.c39b.repo.ProductRepo

class ProductViewModel(val productRepo: ProductRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _products = MutableLiveData<ProductModel?>()
    val products: MutableLiveData<ProductModel?> get() = _products

    private val _allProducts = MutableLiveData<List<ProductModel>?>()
    val allProducts: MutableLiveData<List<ProductModel>?> get() = _allProducts


    //database
    fun addProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            productRepo.addProduct(model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun editProduct(
        id: String, model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            productRepo.editProduct(id, model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun deleteProduct(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            productRepo.deleteProduct(id) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getProductById(
        id: String,
    ) {
        _loading.postValue(true)
        try {
            productRepo.getProductById(id) { success, msg, user ->

                _products.postValue(user)

            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getAllProduct() {
        _loading.postValue(true)

        productRepo.getAllProduct { success, msg, product ->
            if (success) {
//                Log.e("checkpoint", msg)
                _allProducts.postValue(product ?: emptyList())
            }
//            Log.e("checkpoint", msg)

            _loading.postValue(false)
        }
    }


}