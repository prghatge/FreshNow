package com.freshnow.app.screens

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Tests for FN-1: Sign In input validation logic */
class SignInValidationTest {

    private fun isSignInEnabled(email: String, password: String): Boolean =
        email.isNotBlank() && password.isNotBlank()

    private fun isValidEmail(email: String): Boolean =
        email.contains("@") && email.contains(".")

    @Test
    fun `sign in disabled when both fields empty`() {
        assertFalse(isSignInEnabled("", ""))
    }

    @Test
    fun `sign in disabled when email empty`() {
        assertFalse(isSignInEnabled("", "password123"))
    }

    @Test
    fun `sign in disabled when password empty`() {
        assertFalse(isSignInEnabled("user@email.com", ""))
    }

    @Test
    fun `sign in enabled when both fields filled`() {
        assertTrue(isSignInEnabled("user@email.com", "password123"))
    }

    @Test
    fun `sign in disabled with whitespace-only email`() {
        assertFalse(isSignInEnabled("   ", "password123"))
    }

    @Test
    fun `sign in disabled with whitespace-only password`() {
        assertFalse(isSignInEnabled("user@email.com", "   "))
    }

    @Test
    fun `valid email contains at symbol`() {
        assertTrue(isValidEmail("user@freshnow.com"))
    }

    @Test
    fun `invalid email without at symbol`() {
        assertFalse(isValidEmail("userATfreshnow.com"))
    }

    @Test
    fun `invalid email without domain`() {
        assertFalse(isValidEmail("user@"))
    }
}

/** Tests for FN-2: Sign Up validation logic */
class SignUpValidationTest {

    private fun isSignUpEnabled(name: String, email: String, phone: String, password: String): Boolean =
        name.isNotBlank() && email.isNotBlank() && phone.isNotBlank() && password.isNotBlank()

    private fun isValidPhone(phone: String): Boolean =
        phone.all { it.isDigit() || it == '+' || it == '-' || it == ' ' } && phone.filter { it.isDigit() }.length >= 10

    @Test
    fun `sign up disabled when all fields empty`() {
        assertFalse(isSignUpEnabled("", "", "", ""))
    }

    @Test
    fun `sign up disabled when name missing`() {
        assertFalse(isSignUpEnabled("", "a@b.com", "9999999999", "pass"))
    }

    @Test
    fun `sign up disabled when phone missing`() {
        assertFalse(isSignUpEnabled("Pooja", "a@b.com", "", "pass"))
    }

    @Test
    fun `sign up enabled when all fields filled`() {
        assertTrue(isSignUpEnabled("Pooja Rani", "pooja@freshnow.com", "9876543210", "SecurePass1"))
    }

    @Test
    fun `valid 10-digit phone`() {
        assertTrue(isValidPhone("9876543210"))
    }

    @Test
    fun `valid phone with country code`() {
        assertTrue(isValidPhone("+91 98765 43210"))
    }

    @Test
    fun `invalid phone too short`() {
        assertFalse(isValidPhone("12345"))
    }
}
