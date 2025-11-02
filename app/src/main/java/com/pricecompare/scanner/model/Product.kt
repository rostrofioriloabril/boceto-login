package com.pricecompare.scanner.model

data class Product(
    val barcode: String,
    val name: String,
    val brand: String? = null,
    val imageUrl: String? = null,
    val prices: List<Price> = emptyList()
)

data class Price(
    val supermarket: Supermarket,
    val price: Double,
    val currency: String = "ARS",
    val isAvailable: Boolean = true,
    val productUrl: String? = null,
    val lastUpdated: Long = System.currentTimeMillis()
)

enum class Supermarket(val displayName: String, val logoUrl: String? = null) {
    DIA("Supermercados Día"),
    CARREFOUR("Carrefour"),
    CHANGOMAS("Changomas"),
    DIARCO("Diarco"),
    MAKRO("Makro"),
    COTO("Coto"),
    DISCO("Disco"),
    JUMBO("Jumbo");
    
    companion object {
        fun fromString(name: String): Supermarket? {
            return entries.find { it.name.equals(name, ignoreCase = true) }
        }
    }
}

data class PriceComparison(
    val product: Product,
    val lowestPrice: Price?,
    val highestPrice: Price?,
    val averagePrice: Double,
    val pricesSorted: List<Price>
) {
    companion object {
        fun from(product: Product): PriceComparison {
            val availablePrices = product.prices.filter { it.isAvailable }
            val sorted = availablePrices.sortedBy { it.price }
            val average = if (availablePrices.isNotEmpty()) {
                availablePrices.map { it.price }.average()
            } else 0.0
            
            return PriceComparison(
                product = product,
                lowestPrice = sorted.firstOrNull(),
                highestPrice = sorted.lastOrNull(),
                averagePrice = average,
                pricesSorted = sorted
            )
        }
    }
}
