package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.DeliveryBanner
import com.freshnow.app.components.FreshBadge
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.data.Product
import com.freshnow.app.theme.*

@Composable
fun ProductDetailScreen(
    product: Product,
    onAddToCart: (Product, Int) -> Unit,
    onUploadPrescription: () -> Unit,
    onBack: () -> Unit
) {
    var quantity by remember { mutableStateOf(1) }

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Hero image area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(SurfaceAlt),
                contentAlignment = Alignment.Center
            ) {
                Text(product.emoji, style = MaterialTheme.typography.displayLarge.copy(fontSize = androidx.compose.ui.unit.TextUnit(72f, androidx.compose.ui.unit.TextUnitType.Sp)))
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
                ) {
                    Box(
                        modifier = Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(Surface),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                }
                FreshBadge(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp))
            }

            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(product.name, style = MaterialTheme.typography.headlineLarge)
                        Text(product.unit, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 2.dp))
                    }
                    Text("₹${product.price.toInt()}", style = MaterialTheme.typography.headlineLarge, color = Primary)
                }

                Spacer(Modifier.height(4.dp))
                Text(
                    "🌾 Sourced directly from farms • Delivered within ${product.freshnessDays} days of harvest",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )

                if (product.requiresPrescription) {
                    Spacer(Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Warning.copy(alpha = 0.08f))
                            .border(1.dp, Warning.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .padding(14.dp)
                    ) {
                        Column {
                            Text("⚠ Prescription Required", style = MaterialTheme.typography.labelLarge, color = Warning)
                            Text(
                                "A valid prescription from a registered doctor is mandatory to order this medicine.",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Spacer(Modifier.height(12.dp))
                            FreshNowButton(
                                text = "Upload Prescription",
                                onClick = onUploadPrescription,
                                isOutlined = true
                            )
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))
                HorizontalDivider(color = Divider)
                Spacer(Modifier.height(20.dp))

                DeliveryBanner()

                Spacer(Modifier.height(20.dp))
                HorizontalDivider(color = Divider)
                Spacer(Modifier.height(16.dp))

                Text("Why FreshNow?", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(10.dp))

                listOf(
                    "🌿" to "Farm-fresh, never frozen",
                    "🧊" to "Cold-chain maintained",
                    "⚡" to "Delivered in 20 minutes",
                    "✅" to "100% quality guarantee"
                ).forEach { (icon, label) ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(icon, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.width(8.dp))
                        Text(label, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                Spacer(Modifier.height(32.dp))
            }
        }

        // Bottom action bar
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Surface)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Quantity picker
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Border, RoundedCornerShape(10.dp))
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { if (quantity > 1) quantity-- }, modifier = Modifier.size(36.dp)) {
                        Text("−", style = MaterialTheme.typography.titleMedium, color = Primary)
                    }
                    Text("$quantity", style = MaterialTheme.typography.titleMedium, modifier = Modifier.width(28.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    IconButton(onClick = { quantity++ }, modifier = Modifier.size(36.dp)) {
                        Text("+", style = MaterialTheme.typography.titleMedium, color = Primary)
                    }
                }
                FreshNowButton(
                    text = "Add to Cart  ₹${(product.price * quantity).toInt()}",
                    onClick = { onAddToCart(product, quantity) },
                    enabled = !product.requiresPrescription,
                    modifier = Modifier.weight(1f)
                )
            }
            if (product.requiresPrescription) {
                Text(
                    "Upload prescription above to add this item",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
    }
}
