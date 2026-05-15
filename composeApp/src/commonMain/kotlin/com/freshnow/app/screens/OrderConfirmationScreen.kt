package com.freshnow.app.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.theme.*

@Composable
fun OrderConfirmationScreen(
    orderId: String = "FN-20260515-4821",
    estimatedMinutes: Int = 18,
    onTrackOrder: () -> Unit,
    onContinueShopping: () -> Unit
) {
    val pulseAnim = rememberInfiniteTransition(label = "pulse")
    val scale by pulseAnim.animateFloat(
        initialValue = 1f, targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ), label = "scale"
    )

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(56.dp))

            // Animated success icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(PrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("✅", style = MaterialTheme.typography.displayLarge)
            }

            Spacer(Modifier.height(24.dp))

            Text("Order Placed!", style = MaterialTheme.typography.displayMedium, color = Primary)
            Text(
                "Your fresh order is confirmed and our team is\nalready picking the freshest items for you.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(28.dp))

            // Order ID card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Surface)
                    .border(1.dp, Border, RoundedCornerShape(14.dp))
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Order ID", style = MaterialTheme.typography.bodyMedium)
                        Text(orderId, style = MaterialTheme.typography.labelLarge, color = Primary)
                    }
                    HorizontalDivider(color = Divider)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Status", style = MaterialTheme.typography.bodyMedium)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(PrimaryContainer)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("Confirmed", style = MaterialTheme.typography.labelMedium, color = Primary)
                        }
                    }
                    HorizontalDivider(color = Divider)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Payment", style = MaterialTheme.typography.bodyMedium)
                        Text("✓ Paid", style = MaterialTheme.typography.labelLarge, color = Success)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Delivery timer
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Primary)
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("⚡ Estimated Arrival", style = MaterialTheme.typography.labelLarge, color = TextOnPrimary.copy(alpha = 0.8f))
                    Spacer(Modifier.height(4.dp))
                    Text("$estimatedMinutes minutes", style = MaterialTheme.typography.displayMedium, color = TextOnPrimary)
                    Text("Freshness guaranteed on delivery", style = MaterialTheme.typography.labelSmall, color = TextOnPrimary.copy(alpha = 0.7f))
                }
            }

            Spacer(Modifier.height(20.dp))

            // Delivery steps
            DeliveryStepTracker()

            Spacer(Modifier.height(28.dp))

            FreshNowButton(text = "Track Live Order", onClick = onTrackOrder)
            Spacer(Modifier.height(12.dp))
            FreshNowButton(text = "Continue Shopping", onClick = onContinueShopping, isOutlined = true)

            Spacer(Modifier.height(36.dp))
        }
    }
}

@Composable
fun DeliveryStepTracker() {
    val steps = listOf(
        Triple("✅", "Order Confirmed",    true),
        Triple("🧺", "Picking Fresh Items", true),
        Triple("🚴", "Out for Delivery",    false),
        Triple("🏠", "Delivered",           false),
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Surface)
            .border(1.dp, Border, RoundedCornerShape(14.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Delivery Progress", style = MaterialTheme.typography.headlineSmall)
        steps.forEachIndexed { idx, (emoji, label, done) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(if (done) PrimaryContainer else Divider),
                    contentAlignment = Alignment.Center
                ) {
                    Text(emoji, style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (done) TextPrimary else TextSecondary
                )
                Spacer(Modifier.weight(1f))
                if (done) {
                    Text("✓", style = MaterialTheme.typography.labelLarge, color = Success)
                }
            }
            if (idx < steps.lastIndex) {
                Box(
                    modifier = Modifier
                        .padding(start = 17.dp)
                        .width(2.dp)
                        .height(12.dp)
                        .background(if (done) PrimaryLight else Divider)
                )
            }
        }
    }
}
