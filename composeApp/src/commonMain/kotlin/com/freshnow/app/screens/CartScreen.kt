package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.DeliveryBanner
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.data.CartItem
import com.freshnow.app.data.sampleProducts
import com.freshnow.app.theme.*

@Composable
fun CartScreen(
    onCheckout: () -> Unit,
    onBack: () -> Unit
) {
    val cartItems = remember {
        mutableStateListOf(
            CartItem(sampleProducts[0], 2),
            CartItem(sampleProducts[1], 1),
            CartItem(sampleProducts[3], 1),
        )
    }

    val subtotal = cartItems.sumOf { it.product.price * it.quantity }
    val deliveryFee = 0.0
    val total = subtotal + deliveryFee

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Surface)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                }
                Text("My Cart (${cartItems.size})", style = MaterialTheme.typography.headlineMedium)
            }

            if (cartItems.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🛒", style = MaterialTheme.typography.displayLarge)
                        Spacer(Modifier.height(16.dp))
                        Text("Your cart is empty", style = MaterialTheme.typography.headlineSmall)
                        Text("Add fresh items to get started", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        DeliveryBanner()
                        Spacer(Modifier.height(4.dp))
                    }

                    items(cartItems, key = { it.product.id }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrement = {
                                val idx = cartItems.indexOf(item)
                                cartItems[idx] = item.copy(quantity = item.quantity + 1)
                            },
                            onDecrement = {
                                val idx = cartItems.indexOf(item)
                                if (item.quantity > 1) cartItems[idx] = item.copy(quantity = item.quantity - 1)
                                else cartItems.removeAt(idx)
                            }
                        )
                    }

                    item {
                        Spacer(Modifier.height(8.dp))
                        // Price breakdown
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Surface)
                                .border(1.dp, Border, RoundedCornerShape(14.dp))
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Price Details", style = MaterialTheme.typography.headlineSmall)
                            HorizontalDivider(color = Divider)
                            PriceRow("Subtotal", "₹${subtotal.toInt()}")
                            PriceRow("Delivery Fee", if (deliveryFee == 0.0) "FREE ✦" else "₹${deliveryFee.toInt()}", isHighlight = deliveryFee == 0.0)
                            HorizontalDivider(color = Divider)
                            PriceRow("Total", "₹${total.toInt()}", isBold = true)
                        }
                    }
                }

                // Bottom checkout
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Surface)
                        .padding(20.dp)
                ) {
                    FreshNowButton(text = "Proceed to Pay  ₹${total.toInt()}", onClick = onCheckout)
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(item: CartItem, onIncrement: () -> Unit, onDecrement: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SurfaceAlt),
            contentAlignment = Alignment.Center
        ) {
            Text(item.product.emoji, style = MaterialTheme.typography.headlineMedium)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.product.name, style = MaterialTheme.typography.labelLarge)
            Text(item.product.unit, style = MaterialTheme.typography.labelSmall)
            Text("₹${item.product.price.toInt()}", style = MaterialTheme.typography.titleSmall, color = Primary)
        }
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, Border, RoundedCornerShape(8.dp))
                .padding(horizontal = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onDecrement, modifier = Modifier.size(32.dp)) {
                Text("−", style = MaterialTheme.typography.titleSmall, color = Primary)
            }
            Text("${item.quantity}", style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(20.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            IconButton(onClick = onIncrement, modifier = Modifier.size(32.dp)) {
                Text("+", style = MaterialTheme.typography.titleSmall, color = Primary)
            }
        }
    }
}

@Composable
private fun PriceRow(label: String, value: String, isBold: Boolean = false, isHighlight: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = if (isBold) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium)
        Text(value, style = if (isBold) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium, color = if (isHighlight) Success else TextPrimary)
    }
}
