package com.freshnow.app.navigation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Tests for navigation route correctness (covers all FN stories) */
class NavigationTest {

    @Test
    fun `SignIn route is correct`() {
        assertEquals("sign_in", Screen.SignIn.route)
    }

    @Test
    fun `SignUp route is correct`() {
        assertEquals("sign_up", Screen.SignUp.route)
    }

    @Test
    fun `Home route is correct`() {
        assertEquals("home", Screen.Home.route)
    }

    @Test
    fun `Category createRoute includes category name`() {
        val route = Screen.Category.createRoute("Fruits")
        assertEquals("category/Fruits", route)
        assertTrue(route.contains("Fruits"))
    }

    @Test
    fun `Category createRoute with spaces encodes correctly`() {
        val route = Screen.Category.createRoute("Fresh Vegetables")
        assertEquals("category/Fresh Vegetables", route)
    }

    @Test
    fun `ProductDetail createRoute includes product id`() {
        val route = Screen.ProductDetail.createRoute("p1")
        assertEquals("product/p1", route)
    }

    @Test
    fun `PrescriptionUpload route is correct`() {
        assertEquals("prescription_upload", Screen.PrescriptionUpload.route)
    }

    @Test
    fun `Cart route is correct`() {
        assertEquals("cart", Screen.Cart.route)
    }

    @Test
    fun `Payment route is correct`() {
        assertEquals("payment", Screen.Payment.route)
    }

    @Test
    fun `OrderConfirmation route is correct`() {
        assertEquals("order_confirmation", Screen.OrderConfirmation.route)
    }

    @Test
    fun `all routes are distinct`() {
        val routes = listOf(
            Screen.SignIn.route,
            Screen.SignUp.route,
            Screen.Home.route,
            Screen.Category.route,
            Screen.ProductDetail.route,
            Screen.PrescriptionUpload.route,
            Screen.Cart.route,
            Screen.Payment.route,
            Screen.OrderConfirmation.route,
        )
        assertEquals(routes.size, routes.toSet().size, "Duplicate routes found")
    }

    @Test
    fun `Category route template contains placeholder`() {
        assertTrue(Screen.Category.route.contains("{categoryName}"))
    }

    @Test
    fun `ProductDetail route template contains placeholder`() {
        assertTrue(Screen.ProductDetail.route.contains("{productId}"))
    }
}
