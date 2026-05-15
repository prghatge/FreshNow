package com.freshnow.app

import androidx.compose.runtime.*
import com.freshnow.app.data.Product
import com.freshnow.app.data.sampleCategories
import com.freshnow.app.data.sampleProducts
import com.freshnow.app.navigation.Screen
import com.freshnow.app.screens.*
import com.freshnow.app.theme.FreshNowTheme

@Composable
fun App() {
    FreshNowTheme {
        var currentScreen by remember { mutableStateOf<Screen>(Screen.SignIn) }
        var selectedProduct by remember { mutableStateOf<Product?>(null) }
        var cartCount by remember { mutableStateOf(0) }

        when (currentScreen) {
            Screen.SignIn -> SignInScreen(
                onSignIn  = { _, _ -> currentScreen = Screen.Home },
                onSignUp  = { currentScreen = Screen.SignUp }
            )
            Screen.SignUp -> SignUpScreen(
                onSignUp = { currentScreen = Screen.Home },
                onBack   = { currentScreen = Screen.SignIn }
            )
            Screen.Home -> HomeScreen(
                cartItemCount   = cartCount,
                onCategoryClick = { currentScreen = Screen.Category },
                onProductClick  = { product ->
                    selectedProduct = product
                    currentScreen = Screen.ProductDetail
                },
                onCartClick     = { currentScreen = Screen.Cart }
            )
            Screen.Category -> HomeScreen(
                cartItemCount   = cartCount,
                onCategoryClick = {},
                onProductClick  = { product ->
                    selectedProduct = product
                    currentScreen = Screen.ProductDetail
                },
                onCartClick     = { currentScreen = Screen.Cart }
            )
            Screen.ProductDetail -> ProductDetailScreen(
                product              = selectedProduct ?: sampleProducts[0],
                onAddToCart          = { _, qty -> cartCount += qty; currentScreen = Screen.Cart },
                onUploadPrescription = { currentScreen = Screen.PrescriptionUpload },
                onBack               = { currentScreen = Screen.Home }
            )
            Screen.PrescriptionUpload -> PrescriptionUploadScreen(
                onUploadSuccess = { currentScreen = Screen.ProductDetail },
                onBack          = { currentScreen = Screen.ProductDetail }
            )
            Screen.Cart -> CartScreen(
                onCheckout = { currentScreen = Screen.Payment },
                onBack     = { currentScreen = Screen.Home }
            )
            Screen.Payment -> PaymentScreen(
                onPayNow = { currentScreen = Screen.OrderConfirmation },
                onBack   = { currentScreen = Screen.Cart }
            )
            Screen.OrderConfirmation -> OrderConfirmationScreen(
                onTrackOrder        = {},
                onContinueShopping  = { currentScreen = Screen.Home }
            )
            else -> SignInScreen(onSignIn = { _, _ -> currentScreen = Screen.Home }, onSignUp = {})
        }
    }
}
