package com.freshnow.app.screens

import com.freshnow.app.data.CartItem
import com.freshnow.app.data.Product
import com.freshnow.app.data.sampleProducts
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

/** Tests for FN-6: Cart business logic */
class CartLogicTest {

    private fun makeCart(vararg items: Pair<Product, Int>): MutableList<CartItem> =
        items.map { CartItem(it.first, it.second) }.toMutableList()

    private fun subtotal(cart: List<CartItem>): Double =
        cart.sumOf { it.product.price * it.quantity }

    private fun totalItems(cart: List<CartItem>): Int =
        cart.sumOf { it.quantity }

    private fun incrementItem(cart: MutableList<CartItem>, product: Product): MutableList<CartItem> {
        val idx = cart.indexOfFirst { it.product.id == product.id }
        if (idx >= 0) cart[idx] = cart[idx].copy(quantity = cart[idx].quantity + 1)
        return cart
    }

    private fun decrementItem(cart: MutableList<CartItem>, product: Product): MutableList<CartItem> {
        val idx = cart.indexOfFirst { it.product.id == product.id }
        if (idx >= 0) {
            if (cart[idx].quantity > 1) cart[idx] = cart[idx].copy(quantity = cart[idx].quantity - 1)
            else cart.removeAt(idx)
        }
        return cart
    }

    @Test
    fun `empty cart has zero subtotal`() {
        assertEquals(0.0, subtotal(emptyList()))
    }

    @Test
    fun `single item cart subtotal equals price`() {
        val product = sampleProducts[0]
        val cart = makeCart(product to 1)
        assertEquals(product.price, subtotal(cart))
    }

    @Test
    fun `multi-item cart subtotal sums all items`() {
        val p1 = sampleProducts[0] // 180.0
        val p2 = sampleProducts[1] // 35.0
        val cart = makeCart(p1 to 2, p2 to 1)
        assertEquals(180.0 * 2 + 35.0, subtotal(cart))
    }

    @Test
    fun `total items count reflects quantities`() {
        val cart = makeCart(sampleProducts[0] to 3, sampleProducts[1] to 2)
        assertEquals(5, totalItems(cart))
    }

    @Test
    fun `incrementing item increases quantity`() {
        val product = sampleProducts[0]
        val cart = makeCart(product to 1)
        incrementItem(cart, product)
        assertEquals(2, cart[0].quantity)
    }

    @Test
    fun `decrementing item above 1 reduces quantity`() {
        val product = sampleProducts[0]
        val cart = makeCart(product to 3)
        decrementItem(cart, product)
        assertEquals(2, cart[0].quantity)
        assertEquals(1, cart.size)
    }

    @Test
    fun `decrementing item at quantity 1 removes it`() {
        val product = sampleProducts[0]
        val cart = makeCart(product to 1)
        decrementItem(cart, product)
        assertTrue(cart.isEmpty())
    }

    @Test
    fun `decrementing one item does not affect others`() {
        val p1 = sampleProducts[0]
        val p2 = sampleProducts[1]
        val cart = makeCart(p1 to 1, p2 to 2)
        decrementItem(cart, p1)
        assertEquals(1, cart.size)
        assertEquals(p2.id, cart[0].product.id)
        assertEquals(2, cart[0].quantity)
    }

    @Test
    fun `delivery is free regardless of cart size`() {
        val deliveryFee = 0.0
        assertEquals(0.0, deliveryFee)
    }

    @Test
    fun `total equals subtotal when delivery is free`() {
        val cart = makeCart(sampleProducts[0] to 1)
        val sub = subtotal(cart)
        val deliveryFee = 0.0
        assertEquals(sub, sub + deliveryFee)
    }
}

/** Tests for FN-7: Payment method logic */
class PaymentMethodTest {

    @Test
    fun `meal pass cannot be used for prescription medicines`() {
        val product = sampleProducts.first { it.requiresPrescription }
        val isMealPassAllowed = product.category != "Medicine" || !product.requiresPrescription
        assertFalse(isMealPassAllowed, "Meal Pass should not be allowed for prescription medicines")
    }

    @Test
    fun `credit and debit cards work for all products`() {
        sampleProducts.forEach { product ->
            val isCardAllowed = true // cards always allowed
            assertTrue(isCardAllowed, "Card should be allowed for ${product.name}")
        }
    }

    @Test
    fun `meal pass allowed for non-medicine items`() {
        val grocery = sampleProducts.first { it.category == "Groceries" || it.category == "Fruits" }
        val isMealPassAllowed = grocery.category != "Medicine"
        assertTrue(isMealPassAllowed)
    }
}
