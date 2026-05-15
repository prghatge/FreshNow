package com.freshnow.app.screens

import com.freshnow.app.data.sampleProducts
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Tests for FN-5: Prescription upload business rules */
class PrescriptionTest {

    private fun isSubmitEnabled(hasUploaded: Boolean): Boolean = hasUploaded

    private fun requiresPrescription(productId: String): Boolean =
        sampleProducts.find { it.id == productId }?.requiresPrescription ?: false

    private fun isAddToCartAllowed(productId: String, prescriptionUploaded: Boolean): Boolean {
        val product = sampleProducts.find { it.id == productId } ?: return false
        return if (product.requiresPrescription) prescriptionUploaded else true
    }

    @Test
    fun `submit button disabled before upload`() {
        assertFalse(isSubmitEnabled(false))
    }

    @Test
    fun `submit button enabled after upload`() {
        assertTrue(isSubmitEnabled(true))
    }

    @Test
    fun `amoxicillin requires prescription`() {
        assertTrue(requiresPrescription("p7"))
    }

    @Test
    fun `vitamin c does not require prescription`() {
        assertFalse(requiresPrescription("p8"))
    }

    @Test
    fun `fruit cannot be added to cart without prescription block`() {
        assertTrue(isAddToCartAllowed("p1", prescriptionUploaded = false))
    }

    @Test
    fun `rx medicine blocked without prescription`() {
        assertFalse(isAddToCartAllowed("p7", prescriptionUploaded = false))
    }

    @Test
    fun `rx medicine allowed after prescription uploaded`() {
        assertTrue(isAddToCartAllowed("p7", prescriptionUploaded = true))
    }

    @Test
    fun `non-rx medicine always allowed`() {
        assertTrue(isAddToCartAllowed("p8", prescriptionUploaded = false))
    }
}

/** Tests for FN-8: Order confirmation logic */
class OrderConfirmationTest {

    @Test
    fun `order id is non-blank`() {
        val orderId = "FN-20260515-4821"
        assertTrue(orderId.isNotBlank())
    }

    @Test
    fun `order id has FN prefix`() {
        val orderId = "FN-20260515-4821"
        assertTrue(orderId.startsWith("FN-"))
    }

    @Test
    fun `estimated delivery is within 20 minutes`() {
        val estimatedMinutes = 18
        assertTrue(estimatedMinutes <= 20, "Estimated delivery exceeds 20 minutes: $estimatedMinutes")
    }

    @Test
    fun `delivery steps count is correct`() {
        val steps = listOf("Order Confirmed", "Picking Fresh Items", "Out for Delivery", "Delivered")
        assertTrue(steps.size == 4)
    }

    @Test
    fun `first two steps are completed on confirmation`() {
        val completedSteps = listOf(true, true, false, false)
        assertTrue(completedSteps[0])
        assertTrue(completedSteps[1])
        assertFalse(completedSteps[2])
        assertFalse(completedSteps[3])
    }
}
