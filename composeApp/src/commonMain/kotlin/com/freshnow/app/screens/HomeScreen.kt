package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.DeliveryBanner
import com.freshnow.app.components.FreshBadge
import com.freshnow.app.components.SectionHeader
import com.freshnow.app.data.Category
import com.freshnow.app.data.Product
import com.freshnow.app.data.sampleCategories
import com.freshnow.app.data.sampleProducts
import com.freshnow.app.theme.*

@Composable
fun HomeScreen(
    cartItemCount: Int,
    onCategoryClick: (Category) -> Unit,
    onProductClick: (Product) -> Unit,
    onCartClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Surface)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Deliver to", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("📍", style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.width(4.dp))
                    Text("Home — Koramangala", style = MaterialTheme.typography.titleSmall)
                }
            }
            Box {
                IconButton(onClick = onCartClick) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Primary)
                }
                if (cartItemCount > 0) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(Accent)
                            .align(Alignment.TopEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$cartItemCount", style = MaterialTheme.typography.labelSmall, color = TextOnPrimary)
                    }
                }
            }
        }

        // Search bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Surface)
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search fruits, veggies, medicines…", style = MaterialTheme.typography.bodyMedium) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Border,
                    focusedBorderColor   = Primary,
                    unfocusedContainerColor = SurfaceAlt,
                    focusedContainerColor   = SurfaceAlt,
                ),
                singleLine = true
            )
        }

        Spacer(Modifier.height(4.dp))

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            DeliveryBanner()
            Spacer(Modifier.height(24.dp))

            SectionHeader("Shop by Category")
            Spacer(Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(sampleCategories) { cat ->
                    CategoryChip(category = cat, onClick = { onCategoryClick(cat) })
                }
            }

            Spacer(Modifier.height(24.dp))

            SectionHeader("Fresh Today", onAction = {})
            Spacer(Modifier.height(12.dp))
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleProducts.filter { it.category != "Medicine" }.take(6)) { product ->
                ProductCard(product = product, onClick = { onProductClick(product) })
            }
        }

        Spacer(Modifier.height(24.dp))

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            SectionHeader("Medicines & Wellness", onAction = {})
            Text(
                "⚠ Prescription required for marked items",
                style = MaterialTheme.typography.labelSmall,
                color = Warning,
                modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleProducts.filter { it.category == "Medicine" }) { product ->
                ProductCard(product = product, onClick = { onProductClick(product) })
            }
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
fun CategoryChip(category: Category, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(category.emoji, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text(category.name, style = MaterialTheme.typography.labelMedium, color = TextPrimary)
        Text("${category.count} items", style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(148.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SurfaceAlt),
            contentAlignment = Alignment.Center
        ) {
            Text(product.emoji, style = MaterialTheme.typography.displayMedium)
            if (product.requiresPrescription) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Warning.copy(alpha = 0.15f))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text("Rx", style = MaterialTheme.typography.labelSmall, color = Warning)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(product.name, style = MaterialTheme.typography.labelLarge, maxLines = 2)
        Text(product.unit, style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("₹${product.price.toInt()}", style = MaterialTheme.typography.titleSmall, color = Primary)
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(PrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("+", style = MaterialTheme.typography.titleSmall, color = Primary)
            }
        }
    }
}
