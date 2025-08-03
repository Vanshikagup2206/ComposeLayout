package com.vanshika.composelayout.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vanshika.composelayout.R
import com.vanshika.composelayout.data.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductList() {

    val products = listOf(
        Product(
            name = "Pink Flowers",
            price = "$500.00",
            rating = "4.5*",
            review = "(120 reviews)",
            image = R.drawable.pinkflower
        ),
        Product(
            name = "Roses",
            price = "$600.00",
            rating = "4.7*",
            review = "(200 reviews)",
            image = R.drawable.roses
        ),
        Product(
            name = "Purple Flowers",
            price = "$500.00",
            rating = "4.5*",
            review = "(120 reviews)",
            image = R.drawable.purpleflowers
        ),
        Product(
            name = "White flowers",
            price = "$600.00",
            rating = "4.7*",
            review = "(200 reviews)",
            image = R.drawable.whiteflower
        )
    )

    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }

    val filteredProducts = products.filter {
        it.name.contains(query, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            SearchBar(
                query = query,
                onQueryChange = { query = it },
                onSearch = { active = false },
                active = active,
                onActiveChange = { active = it },
                placeholder = { Text(text = "Search Items") },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
            }

            Box{
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Shopping cart",
                    modifier = Modifier
                        .size(36.dp)
                        .align(Alignment.TopEnd)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "0",
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .background(
                            color = Color.Red,
                            shape = RoundedCornerShape(50)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                        .align(Alignment.TopEnd)
                )
            }
        }

        LazyColumn {
            items(filteredProducts) { product ->
                ProductCard(
                    productName = product.name,
                    price = product.price,
                    rating = product.rating,
                    review = product.review,
                    imageId = product.image
                )
            }
        }
    }
}