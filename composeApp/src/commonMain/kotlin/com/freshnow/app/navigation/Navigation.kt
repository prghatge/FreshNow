package com.freshnow.app.navigation

sealed class Screen(val route: String) {
    object SignIn             : Screen("sign_in")
    object SignUp             : Screen("sign_up")
    object Home               : Screen("home")
    object Category           : Screen("category/{categoryName}") {
        fun createRoute(name: String) = "category/$name"
    }
    object ProductDetail      : Screen("product/{productId}") {
        fun createRoute(id: String) = "product/$id"
    }
    object PrescriptionUpload : Screen("prescription_upload")
    object Cart               : Screen("cart")
    object Payment            : Screen("payment")
    object OrderConfirmation  : Screen("order_confirmation")
}
