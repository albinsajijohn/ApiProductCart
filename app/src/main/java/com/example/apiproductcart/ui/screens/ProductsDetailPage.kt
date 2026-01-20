package com.example.apiproductcart.ui.screens

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.apiproductcart.viewmodel.ProductsVm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: ProductsVm,
    navController: NavController
) {
    val product by viewModel.selectedProduct.collectAsState()
    if (product == null) return

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Product Details",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }
                    )
                    {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                    )
                }

            )
            {
                paddingValues ->
                Column(modifier=Modifier.padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()))
                {
                    AsyncImage(
                        model = product!!.thumbnail,
                        contentDescription = "Product Image",
                        modifier = Modifier
                            .padding(bottom = 8.dp))

                    Spacer(modifier=Modifier.height(16.dp))
                    Text(text = product!!.title, style= MaterialTheme.typography.titleLarge)

                    Spacer(modifier=Modifier.height(16.dp))
                    Text(text = product!!.description, style= MaterialTheme.typography.titleMedium)


                    Spacer(modifier=Modifier.height(16.dp))
                    Text(text = "Price: Rs ${product!!.price}", style= MaterialTheme.typography.titleMedium)


                    Spacer(modifier=Modifier.height(16.dp))
                    Text(text = "Category: ${product!!.category}", style= MaterialTheme.typography.titleMedium)








            }
        }


}