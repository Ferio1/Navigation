package com.example.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun OrderDetailsScreen(
    productName: String,
    quantity: Int,
    price: Double, // BARU: Tambahkan parameter price
    onBackClicked: () -> Unit
) {
    // Format harga ke mata uang Rupiah
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    val formattedPrice = formatter.format(price)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Text(text = "Order Details", fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.padding(bottom = 32.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Product Name: $productName", fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))
            Text(text = "Quantity: $quantity", fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))

            // BARU: Tampilkan Harga
            Text(
                text = "Price: $formattedPrice", // Tampilkan harga yang sudah diformat
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }

        Button(
            onClick = onBackClicked,
            modifier = Modifier.width(120.dp)
        ) { Text("Back") }
    }
}