package com.freshnow.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.freshnow.app.components.FreshNowButton
import com.freshnow.app.components.FreshNowTextField
import com.freshnow.app.theme.*

@Composable
fun SignInScreen(
    onSignIn: (email: String, password: String) -> Unit,
    onSignUp: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize().background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(72.dp))

            // Logo area
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(PrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("🌿", style = MaterialTheme.typography.displayMedium)
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "FreshNow",
                style = MaterialTheme.typography.displayMedium,
                color = Primary
            )
            Text(
                text = "Farm-fresh groceries & medicines\ndelivered in 20 minutes",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(Modifier.height(48.dp))

            Text(
                "Welcome back",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "Sign in to continue",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp)
            )

            Spacer(Modifier.height(24.dp))

            FreshNowTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email address",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(Modifier.height(16.dp))

            FreshNowTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(onClick = { passwordVisible = !passwordVisible }, contentPadding = PaddingValues(horizontal = 8.dp)) {
                        Text(
                            text = if (passwordVisible) "Hide" else "Show",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            )

            Spacer(Modifier.height(8.dp))

            TextButton(
                onClick = {},
                modifier = Modifier.align(Alignment.End),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Forgot password?", style = MaterialTheme.typography.labelMedium, color = Accent)
            }

            Spacer(Modifier.height(24.dp))

            FreshNowButton(
                text = "Sign In",
                onClick = { onSignIn(email, password) },
                enabled = email.isNotBlank() && password.isNotBlank()
            )

            Spacer(Modifier.height(24.dp))

            HorizontalDivider(color = Divider)

            Spacer(Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Don't have an account?", style = MaterialTheme.typography.bodyMedium)
                TextButton(onClick = onSignUp, contentPadding = PaddingValues(start = 4.dp)) {
                    Text("Sign up", style = MaterialTheme.typography.labelLarge, color = Primary)
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
