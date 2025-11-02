# 🏪 Cómo Agregar Nuevos Supermercados

Esta guía te explica cómo agregar soporte para nuevos supermercados a la aplicación.

## 📋 Pasos para Agregar un Supermercado

### Paso 1: Agregar al Enum de Supermercados

Abre el archivo: `app/src/main/java/com/pricecompare/scanner/model/Product.kt`

Agrega tu supermercado al enum `Supermarket`:

```kotlin
enum class Supermarket(val displayName: String, val logoUrl: String? = null) {
    DIA("Supermercados Día"),
    CARREFOUR("Carrefour"),
    CHANGOMAS("Changomas"),
    DIARCO("Diarco"),
    MAKRO("Makro"),
    COTO("Coto"),
    DISCO("Disco"),
    JUMBO("Jumbo"),
    
    // ⬇️ Agrega tu nuevo supermercado aquí
    MI_SUPER("Mi Supermercado");
}
```

### Paso 2: Crear el Scraper

Abre el archivo: `app/src/main/java/com/pricecompare/scanner/network/SupermarketApi.kt`

Crea una nueva clase scraper:

```kotlin
class MiSuperScraper : SupermarketScraper {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            // 1. Construir la URL de búsqueda
            val searchUrl = "https://www.misuper.com/buscar?q=$barcode"
            
            // 2. Crear la petición HTTP
            val request = Request.Builder()
                .url(searchUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36")
                .build()

            // 3. Ejecutar la petición
            val response = client.newCall(request).execute()
            if (!response.isSuccessful) return@withContext null

            // 4. Parsear el HTML
            val doc: Document = Jsoup.parse(response.body?.string() ?: "")
            
            // 5. Extraer el precio (ajusta el selector CSS según el sitio)
            val priceElement = doc.selectFirst(".precio, [class*='price']")
            val priceText = priceElement?.text()?.replace("[^0-9,.]".toRegex(), "")
            
            // 6. Convertir a número y retornar
            priceText?.replace(",", ".")?.toDoubleOrNull()?.let { price ->
                Price(
                    supermarket = Supermarket.MI_SUPER,
                    price = price,
                    isAvailable = true,
                    productUrl = searchUrl
                )
            }
        } catch (e: Exception) {
            // En caso de error, retornar null
            null
        }
    }
}
```

### Paso 3: Registrar el Scraper

En el mismo archivo `SupermarketApi.kt`, agrega tu scraper a la lista:

```kotlin
class PriceComparisonService {
    private val scrapers: List<SupermarketScraper> = listOf(
        DiaArgentinaScraper(),
        CarrefourArgentinaScraper(),
        ChangomasScraper(),
        DiarcoScraper(),
        MakroScraper(),
        
        // ⬇️ Agrega tu scraper aquí
        MiSuperScraper()
    )
    
    // ... resto del código
}
```

## 🔍 Cómo Encontrar los Selectores CSS

Para extraer correctamente los precios, necesitas identificar los selectores CSS del sitio web:

### Método 1: Usando el Inspector del Navegador

1. Abre el sitio web del supermercado en Chrome/Firefox
2. Busca un producto
3. Haz clic derecho en el precio → **"Inspeccionar"**
4. Observa las clases CSS del elemento:
   ```html
   <span class="product-price">$1,234.56</span>
   ```
5. Usa `.product-price` como selector

### Método 2: Usando Jsoup Selectores

Ejemplos de selectores comunes:

```kotlin
// Por clase CSS
doc.selectFirst(".precio")
doc.selectFirst(".product-price")

// Por ID
doc.selectFirst("#precio")

// Por atributo
doc.selectFirst("[data-price]")

// Combinados
doc.selectFirst(".product .price-container .final-price")

// Múltiples opciones (prueba el primero que encuentre)
doc.selectFirst(".precio, .product-price, [data-price]")
```

## 🧪 Probar tu Scraper

### Opción 1: Crear un Test Unitario

Crea un archivo de test en: `app/src/test/java/com/pricecompare/scanner/`

```kotlin
class MiSuperScraperTest {
    @Test
    fun testSearchProduct() = runBlocking {
        val scraper = MiSuperScraper()
        val result = scraper.searchProduct("7790895000010")
        
        assertNotNull(result)
        assertTrue(result!!.price > 0)
        assertEquals(Supermarket.MI_SUPER, result.supermarket)
    }
}
```

### Opción 2: Probar en la App

1. Compila la app con tu nuevo scraper
2. Instala en un dispositivo
3. Escanea un código de barras
4. Verifica que aparezca tu supermercado en los resultados

## 📝 Ejemplos de Scrapers Reales

### Ejemplo 1: Scraper Simple (Precio en Texto)

```kotlin
class SimpleStoreScraper : SupermarketScraper {
    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            val url = "https://www.tienda.com/producto/$barcode"
            val doc = Jsoup.connect(url).get()
            
            val priceText = doc.selectFirst(".price")?.text()
            val price = priceText?.replace("[^0-9.]".toRegex(), "")?.toDoubleOrNull()
            
            price?.let {
                Price(
                    supermarket = Supermarket.SIMPLE_STORE,
                    price = it,
                    isAvailable = true,
                    productUrl = url
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}
```

### Ejemplo 2: Scraper con API JSON

```kotlin
class ApiStoreScraper : SupermarketScraper {
    private val client = OkHttpClient()
    private val gson = Gson()
    
    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        try {
            val url = "https://api.tienda.com/products?ean=$barcode"
            val request = Request.Builder().url(url).build()
            val response = client.newCall(request).execute()
            
            val json = response.body?.string()
            val product = gson.fromJson(json, ProductResponse::class.java)
            
            Price(
                supermarket = Supermarket.API_STORE,
                price = product.price,
                isAvailable = product.available,
                productUrl = product.url
            )
        } catch (e: Exception) {
            null
        }
    }
    
    data class ProductResponse(
        val price: Double,
        val available: Boolean,
        val url: String
    )
}
```

### Ejemplo 3: Scraper con Datos Simulados (Para Testing)

```kotlin
class MockStoreScraper : SupermarketScraper {
    override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
        delay(500) // Simular latencia de red
        
        Price(
            supermarket = Supermarket.MOCK_STORE,
            price = (Math.random() * 1000 + 500), // Precio aleatorio
            isAvailable = true,
            productUrl = "https://www.mockstore.com"
        )
    }
}
```

## ⚠️ Consideraciones Importantes

### 1. Legalidad del Web Scraping
- Verifica los términos de servicio del sitio web
- Respeta el archivo `robots.txt`
- No hagas demasiadas peticiones (rate limiting)
- Considera usar APIs oficiales si están disponibles

### 2. Manejo de Errores
- Siempre usa try-catch
- Retorna `null` si no se encuentra el producto
- Loguea errores para debugging

### 3. Performance
- Usa timeouts razonables (10 segundos)
- Las peticiones se hacen en paralelo automáticamente
- No bloquees el hilo principal

### 4. Mantenimiento
- Los sitios web cambian frecuentemente
- Revisa y actualiza los selectores periódicamente
- Considera agregar tests automatizados

## 🔧 Debugging

### Ver logs en Android Studio:

```kotlin
override suspend fun searchProduct(barcode: String): Price? = withContext(Dispatchers.IO) {
    try {
        Log.d("MiSuperScraper", "Buscando producto: $barcode")
        
        val doc = Jsoup.connect(url).get()
        Log.d("MiSuperScraper", "HTML obtenido: ${doc.html()}")
        
        val priceElement = doc.selectFirst(".price")
        Log.d("MiSuperScraper", "Precio encontrado: ${priceElement?.text()}")
        
        // ... resto del código
    } catch (e: Exception) {
        Log.e("MiSuperScraper", "Error: ${e.message}", e)
        null
    }
}
```

### Ver logs en Logcat:
1. Abre Android Studio
2. Ve a la pestaña **Logcat**
3. Filtra por "MiSuperScraper"

## 📚 Recursos Útiles

- **Jsoup Documentation**: https://jsoup.org/
- **CSS Selectors Reference**: https://www.w3schools.com/cssref/css_selectors.asp
- **OkHttp Documentation**: https://square.github.io/okhttp/
- **Kotlin Coroutines**: https://kotlinlang.org/docs/coroutines-overview.html

## ✅ Checklist

Antes de considerar completo tu scraper:

- [ ] Agregado al enum `Supermarket`
- [ ] Clase scraper creada
- [ ] Registrado en `PriceComparisonService`
- [ ] Probado con códigos de barras reales
- [ ] Manejo de errores implementado
- [ ] Logs de debugging agregados
- [ ] Documentado en comentarios

---

**¡Listo! Ahora tu supermercado aparecerá en las comparaciones de precios.** 🎉
