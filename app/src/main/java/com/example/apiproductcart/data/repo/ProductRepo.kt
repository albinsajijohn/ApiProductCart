package com.example.apiproductcart.data.repo

import com.example.apiproductcart.data.service.ProductInstance

class ProductRepo {
    suspend fun getProducts() = ProductInstance.api.getProducts()
}

