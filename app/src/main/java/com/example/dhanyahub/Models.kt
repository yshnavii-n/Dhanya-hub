package com.example.dhanyahub

data class MandiPrice(
    val city: String,
    val millet: String,
    val currentPrice: Double,
    val trend: String, // "Up", "Down"
    val high7Days: Double,
    val low7Days: Double
)

data class Recipe(
    val id: Int,
    val name: String,
    val milletType: String,
    val imageUrl: String,
    val steps: List<String>,
    var isSaved: Boolean = false
)

data class HealthBenefit(
    val milletName: String,
    val benefit: String,
    val fact: String
)
