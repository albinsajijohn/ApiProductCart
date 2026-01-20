package com.example.apiproductcart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiproductcart.data.model.Product
import com.example.apiproductcart.data.repo.ProductRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductsVm: ViewModel (){
    private val productRepo = ProductRepo()
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct

    val loading=MutableStateFlow(true)
    init {
        fetchProducts()

    }

    private fun fetchProducts() {
       viewModelScope.launch {
           loading.value=true
           _products.value=productRepo.getProducts().products
           loading.value=false
       }
    }
    fun selectProduct(product: Product) {
        _selectedProduct.value = product
    }


}