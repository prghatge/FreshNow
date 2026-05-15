package com.freshnow.app.data

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Tests for FN-4: Product model correctness */
class ProductTest {

    @Test
    fun `product has correct default values`() {
        val product = Product("p1", "Apple", "Fruits", 50.0, "kg", "🍎", 3)
        assertFalse(product.requiresPrescription)
        assertTrue(product.inStock)
        assertEquals(0, product.discount)
    }

    @Test
    fun `medicine product requires prescription flag`() {
        val medicine = Product("m1", "Amoxicillin", "Medicine", 100.0, "strip", "💊", 365, requiresPrescription = true)
        assertTrue(medicine.requiresPrescription)
    }

    @Test
    fun `cart item total price calculation`() {
        val product = Product("p1", "Mango", "Fruits", 180.0, "kg", "🥭", 3)
        val cartItem = CartItem(product, quantity = 3)
        val total = cartItem.product.price * cartItem.quantity
        assertEquals(540.0, total)
    }

    @Test
    fun `cart item with quantity one has same price as product`() {
        val product = Product("p2", "Spinach", "Vegetables", 35.0, "bunch", "🌿", 2)
        val cartItem = CartItem(product, quantity = 1)
        assertEquals(product.price, cartItem.product.price * cartItem.quantity)
    }
}

/** Tests for FN-3, FN-4: Sample data integrity */
class SampleDataTest {

    @Test
    fun `sample products list is not empty`() {
        assertTrue(sampleProducts.isNotEmpty())
    }

    @Test
    fun `sample categories list is not empty`() {
        assertTrue(sampleCategories.isNotEmpty())
    }

    @Test
    fun `all sample products have non-blank names`() {
        sampleProducts.forEach { product ->
            assertTrue(product.name.isNotBlank(), "Product id=${product.id} has blank name")
        }
    }

    @Test
    fun `all sample products have positive prices`() {
        sampleProducts.forEach { product ->
            assertTrue(product.price > 0, "Product ${product.name} has non-positive price: ${product.price}")
        }
    }

    @Test
    fun `all products have unique ids`() {
        val ids = sampleProducts.map { it.id }
        assertEquals(ids.size, ids.toSet().size, "Duplicate product IDs found")
    }

    @Test
    fun `medicine products are marked correctly`() {
        val medicines = sampleProducts.filter { it.category == "Medicine" }
        assertTrue(medicines.isNotEmpty(), "No medicine products in sample data")
    }

    @Test
    fun `prescription medicines require prescription`() {
        val prescriptionMeds = sampleProducts.filter { it.requiresPrescription }
        prescriptionMeds.forEach { med ->
            assertEquals("Medicine", med.category, "${med.name} requires prescription but is not in Medicine category")
        }
    }

    @Test
    fun `freshness days is positive for all products`() {
        sampleProducts.forEach { product ->
            assertTrue(product.freshnessDays > 0, "${product.name} has non-positive freshnessDays")
        }
    }

    @Test
    fun `category count reflects available items`() {
        sampleCategories.forEach { cat ->
            assertTrue(cat.count > 0, "Category ${cat.name} has zero count")
        }
    }

    @Test
    fun `Medicine category exists in categories`() {
        val medicineCategory = sampleCategories.find { it.name == "Medicine" }
        assertTrue(medicineCategory != null, "Medicine category missing")
    }
}
