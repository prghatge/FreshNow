package com.freshnow.app.data

data class Product(
    val id: String,
    val name: String,
    val category: String,
    val price: Double,
    val unit: String,
    val emoji: String,
    val freshnessDays: Int,
    val requiresPrescription: Boolean = false,
    val inStock: Boolean = true,
    val discount: Int = 0
)

data class CartItem(
    val product: Product,
    val quantity: Int
)

data class Category(
    val name: String,
    val emoji: String,
    val count: Int
)

val sampleCategories = listOf(
    Category("Fruits",     "🍎", 48),
    Category("Vegetables", "🥦", 62),
    Category("Groceries",  "🛒", 120),
    Category("Dairy",      "🥛", 34),
    Category("Bakery",     "🍞", 28),
    Category("Medicine",   "💊", 86),
)

val sampleProducts = listOf(
    Product("p1", "Alphonso Mangoes",   "Fruits",     180.0, "kg",  "🥭", 3),
    Product("p2", "Organic Spinach",    "Vegetables", 35.0,  "bunch","🌿", 2),
    Product("p3", "Cherry Tomatoes",    "Vegetables", 55.0,  "250g","🍅", 4),
    Product("p4", "Farm Eggs",          "Dairy",      72.0,  "dozen","🥚", 7),
    Product("p5", "Whole Milk",         "Dairy",      28.0,  "500ml","🥛", 3),
    Product("p6", "Sourdough Loaf",     "Bakery",     85.0,  "loaf","🍞", 2),
    Product("p7", "Amoxicillin 500mg",  "Medicine",   120.0, "strip","💊", 365, requiresPrescription = true),
    Product("p8", "Vitamin C 1000mg",   "Medicine",   95.0,  "30 tabs","💊", 365),
    Product("p9", "Strawberries",       "Fruits",     90.0,  "250g","🍓", 3),
    Product("p10","Baby Carrots",       "Vegetables", 45.0,  "500g","🥕", 5),
)
