package com.example.exercisestatehoisting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercisestatehoisting.data.Product
import com.example.exercisestatehoisting.ui.theme.ExerciseStateHoistingTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExerciseStateHoistingTheme {
                ShoppingCart()
            }
        }
    }
}

@Composable
fun ProductItem(
    product: Product,
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row (
        modifier= modifier
            .fillMaxWidth()
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = product.name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Text(
                text = formatPrice(product.price)
            )
        }
        Row (
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    onQuantityChange(quantity - 1)
                },
                enabled = quantity > 0,
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Decrease quantity")
            }
            Text(
                text = quantity.toString()
            )
            Button(
                onClick = {
                    onQuantityChange(quantity + 1)
                },
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Decrease quantity")
            }
        }
    }
}

fun formatPrice(price: Double): String {
    return NumberFormat.getCurrencyInstance().format(price)
}

@Composable
fun ShoppingCart(modifier: Modifier = Modifier) {
    val quantities = remember { mutableStateMapOf<Int, Int>() }

    val sampleProducts: List<Product> = listOf(
        Product(1, "Laptop", 999.99),
        Product(2, "Wireless Mouse", 29.99),
        Product(3, "Keyboard", 79.99),
        Product(4, "USB-C Cable", 12.99),
        Product(5, "Headphones", 149.99)
    )

    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Shopping Cart",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn (modifier = Modifier.weight(1f)) {
            items(sampleProducts) { product ->
                ProductItem(
                    product = product,
                    quantity = quantities.getOrDefault(product.id, 0),
                    onQuantityChange = { newQuantity ->
                        quantities[product.id] = newQuantity
                    }
                )
                Divider()
            }
        }

        CartSummary(
            products = sampleProducts,
            quantities = quantities
        )
    }
}

/**
 * A composable that displays the total number of items and the total price.
 */
@Composable
fun CartSummary(
    products: List<Product>,
    quantities: Map<Int, Int>,
    modifier: Modifier = Modifier
) {
    // Calculate the total number of items by summing all quantities.
    val totalItems = quantities.values.sum()

    // Calculate the total price by mapping each entry in the quantities map
    // to its price and summing them up.
    val totalPrice = quantities.entries.sumOf { (productId, quantity) ->
        val product = products.find { it.id == productId }
        (product?.price ?: 0.0) * quantity
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = "Total Items: $totalItems",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            // Format the price to two decimal places.
            text = formatPrice(totalPrice),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ExerciseStateHoistingTheme {
//        ProductItem(
//            product = Product(1, "Laptop", 999.99),
//            quantity = 1,
//            onQuantityChange = {}
//        )
        ShoppingCart()
    }
}