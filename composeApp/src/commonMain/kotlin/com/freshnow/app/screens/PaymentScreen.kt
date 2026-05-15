package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.components.FreshNowTextField
import com.freshnow.app.theme.*

enum class PaymentMethod(val label: String, val emoji: String, val description: String) {
    CREDIT_CARD("Credit Card",  "💳", "Visa, Mastercard, Amex"),
    DEBIT_CARD( "Debit Card",   "🏦", "All bank debit cards"),
    MEAL_PASS(  "Meal Pass",    "🍽", "Sodexo, Zeta, Pluxee"),
}

@Composable
fun PaymentScreen(
    totalAmount: Int = 283,
    onPayNow: () -> Unit,
    onBack: () -> Unit
) {
    var selectedMethod by remember { mutableStateOf(PaymentMethod.CREDIT_CARD) }
    var cardNumber by remember { mutableStateOf("") }
    var cardHolder by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var mealPassNumber by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                }
                Text("Payment", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(start = 4.dp))
            }

            Spacer(Modifier.height(8.dp))

            // Amount card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Primary)
                    .padding(20.dp)
            ) {
                Column {
                    Text("Total Amount", style = MaterialTheme.typography.labelLarge, color = TextOnPrimary.copy(alpha = 0.75f))
                    Text("₹$totalAmount", style = MaterialTheme.typography.displayMedium, color = TextOnPrimary)
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⚡ ", style = MaterialTheme.typography.bodySmall)
                        Text("Estimated delivery in 20 minutes", style = MaterialTheme.typography.labelSmall, color = TextOnPrimary.copy(alpha = 0.8f))
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
            Text("Select Payment Method", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(12.dp))

            // Payment method selector
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                PaymentMethod.entries.forEach { method ->
                    PaymentMethodTile(
                        method = method,
                        selected = selectedMethod == method,
                        onClick = { selectedMethod = method }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Form based on method
            when (selectedMethod) {
                PaymentMethod.CREDIT_CARD, PaymentMethod.DEBIT_CARD -> {
                    Text("Card Details", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(14.dp))
                    FreshNowTextField(
                        value = cardNumber,
                        onValueChange = { if (it.length <= 19) cardNumber = it },
                        label = "Card Number",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    Spacer(Modifier.height(14.dp))
                    FreshNowTextField(
                        value = cardHolder,
                        onValueChange = { cardHolder = it },
                        label = "Cardholder Name"
                    )
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        FreshNowTextField(
                            value = expiry,
                            onValueChange = { if (it.length <= 5) expiry = it },
                            label = "MM/YY",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                        FreshNowTextField(
                            value = cvv,
                            onValueChange = { if (it.length <= 3) cvv = it },
                            label = "CVV",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                PaymentMethod.MEAL_PASS -> {
                    Text("Meal Pass Details", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(14.dp))
                    FreshNowTextField(
                        value = mealPassNumber,
                        onValueChange = { mealPassNumber = it },
                        label = "Meal Pass Card Number",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    Spacer(Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(SurfaceAlt)
                            .padding(12.dp)
                    ) {
                        Text(
                            "💡 Meal Pass can only be used for grocery & food items. Medicines must be paid via card.",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            }

            Spacer(Modifier.height(28.dp))

            FreshNowButton(text = "Pay ₹$totalAmount Securely", onClick = onPayNow)

            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🔒 ", style = MaterialTheme.typography.labelSmall)
                Text("256-bit SSL encrypted · PCI-DSS compliant", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun PaymentMethodTile(method: PaymentMethod, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) PrimaryContainer else Surface)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) Primary else Border,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(method.emoji, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.width(36.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(method.label, style = MaterialTheme.typography.labelLarge)
            Text(method.description, style = MaterialTheme.typography.labelSmall)
        }
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(selectedColor = Primary)
        )
    }
}
