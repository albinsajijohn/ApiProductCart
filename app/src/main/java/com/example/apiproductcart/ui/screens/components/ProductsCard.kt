package com.example.apiproductcart.ui.screens.components


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.apiproductcart.data.model.Product

@Composable
fun ProductsCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier=Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Row(modifier=Modifier
            .padding(12.dp)
            ) {
            AsyncImage(
                model = product.thumbnail,
                contentDescription = "product Image",
                modifier = Modifier
                    .size(70.dp)
                    .background(
                        color = Color(0xFFFCE4EC), // soft pink
                        shape = RoundedCornerShape(12.dp)
                    )
            )

            Spacer(modifier=Modifier.width(12.dp))
            Column(modifier=Modifier
                .fillMaxHeight()
                .weight(1f),
                verticalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier=Modifier.height(5.dp))
                    Text(
                        text = "Rs: ${product.price}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Button(
                    onClick = onClick,
                    modifier= Modifier.align(Alignment.End),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text("View Details")
                }
            }

        }
    }

}