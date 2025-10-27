package com.example.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun HomeScreen(
    // Fungsi navigasi sekarang menerima price (Double)
    onNavigateToDetails: (productName: String, quantity: Int, price: Double) -> Unit
) {
    var productName by remember { mutableStateOf("") }
    var quantityText by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") } // BARU: State untuk harga

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ... (Judul) ...
        Text(
            text = "Your Order Details",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Input Product Name
        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            label = { Text("Product Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        // Input Quantity
        OutlinedTextField(
            value = quantityText,
            onValueChange = { quantityText = it.filter { it.isDigit() } },
            label = { Text("Quantity") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        // BARU: Input Price
        OutlinedTextField(
            value = priceText,
            onValueChange = { newText ->
                // Filter untuk angka (termasuk titik/koma desimal opsional)
                priceText = newText.filter { it.isDigit() || it == '.' }
            },
            label = { Text("Price (per unit)") }, // Label baru
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Keyboard desimal
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.End)
        ) {
            OutlinedButton(
                onClick = {
                    productName = ""
                    quantityText = ""
                    priceText = ""
                }
            ) { Text("Clear") }

            Button(
                onClick = {
                    val quantity = quantityText.toIntOrNull() ?: 0
                    val price = priceText.toDoubleOrNull() ?: 0.0 // Konversi harga ke Double
                    if (productName.isNotBlank() && quantity > 0 && price >= 0) {
                        onNavigateToDetails(productName, quantity, price)
                    }
                },
                enabled = productName.isNotBlank() && quantityText.isNotBlank() && priceText.isNotBlank(),
            ) { Text("Submit") }
        }
    }
}