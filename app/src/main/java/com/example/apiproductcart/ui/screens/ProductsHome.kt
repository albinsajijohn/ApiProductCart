package com.example.apiproductcart.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.apiproductcart.ui.screens.components.ProductsCard
import com.example.apiproductcart.viewmodel.ProductsVm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: ProductsVm, navController: NavController) {
    val products by viewModel.products.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Products") }) }) {
        paddingValues -> 
        if (loading) {
            Box(modifier=Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center)
            {
                CircularProgressIndicator()
                
            }
        }else{
            LazyColumn(modifier=Modifier.padding(paddingValues).fillMaxSize(), contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(products) { product ->
                    ProductsCard(product) {
                        viewModel.selectProduct(product)
                        navController.navigate("detail_screen")
                    }
                }
            }
        }
        
    }


}