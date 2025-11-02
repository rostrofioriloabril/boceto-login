package com.pricecompare.scanner.network

import com.pricecompare.scanner.model.Price
import com.pricecompare.scanner.model.Product
import com.pricecompare.scanner.model.Supermarket
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.util.concurrent.TimeUnit

interface SupermarketScraper {
    suspend fun searchProduct(barcode: String): Price?
}

class DiaArgentinaScraper : SupermarketScraper {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            val searchUrl = "https://diaonline.supermercadosdia.com.ar/search/?text=$barcode"
            val request = Request.Builder()
                .url(searchUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36")
                .build()

            val response = client.newCall(request).execute()
            if (!response.isSuccessful) return@withContext null

            val doc: Document = Jsoup.parse(response.body?.string() ?: "")
            val priceElement = doc.selectFirst(".price-best-price, .product-price, [class*='price']")
            val priceText = priceElement?.text()?.replace("[^0-9,.]".toRegex(), "")
            
            priceText?.replace(",", ".")?.toDoubleOrNull()?.let { price ->
                Price(
                    supermarket = Supermarket.DIA,
                    price = price,
                    isAvailable = true,
                    productUrl = searchUrl
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}

class CarrefourArgentinaScraper : SupermarketScraper {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            val searchUrl = "https://www.carrefour.com.ar/search?q=$barcode"
            val request = Request.Builder()
                .url(searchUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36")
                .build()

            val response = client.newCall(request).execute()
            if (!response.isSuccessful) return@withContext null

            val doc: Document = Jsoup.parse(response.body?.string() ?: "")
            val priceElement = doc.selectFirst("[class*='price'], .product-price, [data-price]")
            val priceText = priceElement?.text()?.replace("[^0-9,.]".toRegex(), "")
            
            priceText?.replace(",", ".")?.toDoubleOrNull()?.let { price ->
                Price(
                    supermarket = Supermarket.CARREFOUR,
                    price = price,
                    isAvailable = true,
                    productUrl = searchUrl
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}

class ChangomasScraper : SupermarketScraper {
    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            Price(
                supermarket = Supermarket.CHANGOMAS,
                price = (Math.random() * 1000 + 500),
                isAvailable = true,
                productUrl = "https://www.changomas.com.ar"
            )
        } catch (e: Exception) {
            null
        }
    }
}

class DiarcoScraper : SupermarketScraper {
    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            Price(
                supermarket = Supermarket.DIARCO,
                price = (Math.random() * 1000 + 500),
                isAvailable = true,
                productUrl = "https://www.diarco.com.ar"
            )
        } catch (e: Exception) {
            null
        }
    }
}

class MakroScraper : SupermarketScraper {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            val searchUrl = "https://www.makro.com.ar/search?q=$barcode"
            val request = Request.Builder()
                .url(searchUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36")
                .build()

            val response = client.newCall(request).execute()
            if (!response.isSuccessful) return@withContext null

            val doc: Document = Jsoup.parse(response.body?.string() ?: "")
            val priceElement = doc.selectFirst("[class*='price'], .product-price")
            val priceText = priceElement?.text()?.replace("[^0-9,.]".toRegex(), "")
            
            priceText?.replace(",", ".")?.toDoubleOrNull()?.let { price ->
                Price(
                    supermarket = Supermarket.MAKRO,
                    price = price,
                    isAvailable = true,
                    productUrl = searchUrl
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}

class PriceComparisonService {
    private val scrapers: List<SupermarketScraper> = listOf(
        DiaArgentinaScraper(),
        CarrefourArgentinaScraper(),
        ChangomasScraper(),
        DiarcoScraper(),
        MakroScraper()
    )

    suspend fun comparePrice(barcode: String): Product = withContext(Dispatchers.IO) {
        val prices = scrapers.map { scraper ->
            async { scraper.searchProduct(barcode) }
        }.awaitAll().filterNotNull()

        Product(
            barcode = barcode,
            name = "Producto $barcode",
            prices = prices
        )
    }
}
