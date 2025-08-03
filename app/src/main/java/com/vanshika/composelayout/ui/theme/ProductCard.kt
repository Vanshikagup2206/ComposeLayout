package com.vanshika.composelayout.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun ProductCard(
    productName: String,
    price: String,
    rating: String,
    review: String,
    imageId: Int
) {
    var value by rememberSaveable { mutableStateOf(0) }
    var isLike by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color.White)
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = imageId),
                contentDescription = productName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = productName,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = price,
                fontSize = 18.sp,
                color = Color.Blue,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = rating,
                fontSize = 14.sp,
                color = Color.Gray
            )

            Text(
                text = review,
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Button(onClick = {
                    value++
                }) {
                    Text(text = "+")
                }

                Spacer(modifier = Modifier.width(5.dp))

                Text(text = value.toString())

                Spacer(modifier = Modifier.width(5.dp))

                Button(onClick = {
                    if (value > 0)
                        value--
                    else
                        value = 0
                }) {
                    Text(text = "-")
                }

                val image = if (isLike)
                    Icons.Filled.Favorite
                else
                    Icons.Outlined.Favorite

                val color = if (isLike)
                    Color.Red
                else
                    Color.Gray

                IconButton(onClick = { isLike = !isLike }) {
                    Icon(
                        imageVector = image,
                        contentDescription = "",
                        tint = color
                    )
                }
            }

            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(text = "Add to cart")
            }
        }
    }
}