# Comparador de Precios - Aplicación Android

Una aplicación Android nativa que permite escanear códigos de barras de productos y comparar precios entre diferentes supermercados argentinos.

## 🚀 Características

- **Escaneo de Códigos de Barras**: Utiliza la cámara del dispositivo con Google ML Kit para escanear códigos EAN-13/UPC
- **Comparación de Precios**: Compara precios entre múltiples supermercados:
  - Supermercados Día
  - Carrefour
  - Changomas
  - Diarco
  - Makro
  - Y más...
- **Interfaz Moderna**: Diseñada con Jetpack Compose y Material Design 3
- **Entrada Manual**: Opción para ingresar códigos de barras manualmente
- **Mejor Precio Destacado**: Identifica automáticamente el precio más bajo

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Kotlin
- **UI Framework**: Jetpack Compose
- **Arquitectura**: MVVM (Model-View-ViewModel)
- **Escaneo de Códigos**: Google ML Kit Barcode Scanning
- **Cámara**: CameraX
- **Web Scraping**: Jsoup + OkHttp
- **Async**: Kotlin Coroutines + Flow
- **Mínimo SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## 📋 Requisitos Previos

Para compilar esta aplicación necesitas:

1. **Android Studio** (versión Hedgehog o superior)
2. **JDK 8 o superior**
3. **Android SDK** con:
   - Android SDK Platform 34
   - Android SDK Build-Tools 34.0.0
   - Android SDK Command-line Tools

## 🔧 Instalación y Compilación

### Opción 1: Usando Android Studio (Recomendado)

1. Abre Android Studio
2. Selecciona "Open an Existing Project"
3. Navega a la carpeta del proyecto y ábrela
4. Espera a que Gradle sincronice las dependencias
5. Conecta un dispositivo Android o inicia un emulador
6. Haz clic en el botón "Run" (▶️) o presiona Shift+F10

### Opción 2: Usando Línea de Comandos

```bash
# En el directorio raíz del proyecto

# Para compilar el APK debug
./gradlew assembleDebug

# El APK se generará en:
# app/build/outputs/apk/debug/app-debug.apk

# Para instalar directamente en un dispositivo conectado
./gradlew installDebug

# Para compilar APK release (requiere configuración de firma)
./gradlew assembleRelease
```

### En Windows:
```cmd
gradlew.bat assembleDebug
```

## 📱 Instalación del APK

Una vez compilado el APK:

1. Copia el archivo `app-debug.apk` a tu dispositivo Android
2. En el dispositivo, ve a **Configuración > Seguridad**
3. Habilita **"Instalar aplicaciones de fuentes desconocidas"** o **"Permitir de esta fuente"**
4. Abre el archivo APK desde el explorador de archivos
5. Toca **"Instalar"**

## 🔑 Permisos Requeridos

La aplicación solicita los siguientes permisos:

- **CAMERA**: Para escanear códigos de barras
- **INTERNET**: Para consultar precios en línea
- **ACCESS_NETWORK_STATE**: Para verificar conectividad

## 📖 Uso de la Aplicación

1. **Inicio**: Al abrir la app, verás dos opciones:
   - Escanear código de barras
   - Ingresar código manualmente

2. **Escaneo**: 
   - Toca "Escanear Código de Barras"
   - Otorga permiso de cámara si se solicita
   - Apunta la cámara al código de barras del producto
   - La app escaneará automáticamente

3. **Resultados**:
   - Verás una lista de precios ordenados de menor a mayor
   - El mejor precio estará destacado en verde
   - Puedes ver el nombre del supermercado y el precio

4. **Nueva Búsqueda**:
   - Toca "Escanear Otro Producto" para realizar una nueva búsqueda

## 🏗️ Estructura del Proyecto

```
app/
├── src/main/
│   ├── java/com/pricecompare/scanner/
│   │   ├── model/              # Modelos de datos
│   │   │   └── Product.kt
│   │   ├── network/            # Servicios de red y scraping
│   │   │   └── SupermarketApi.kt
│   │   ├── viewmodel/          # ViewModels
│   │   │   └── ScannerViewModel.kt
│   │   ├── ui/                 # Componentes de UI
│   │   │   ├── BarcodeScanner.kt
│   │   │   ├── MainScreen.kt
│   │   │   ├── PriceComparisonScreen.kt
│   │   │   └── theme/
│   │   └── MainActivity.kt
│   ├── res/                    # Recursos
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## 🔄 Cómo Funciona

1. **Escaneo**: La app usa CameraX y ML Kit para detectar códigos de barras en tiempo real
2. **Búsqueda**: Una vez detectado, el código se envía a los servicios de scraping
3. **Web Scraping**: Se realizan consultas paralelas a las páginas web de los supermercados
4. **Extracción**: Se extraen los precios usando Jsoup para parsear el HTML
5. **Comparación**: Los precios se ordenan y se presenta el mejor precio
6. **Visualización**: La UI muestra los resultados de forma clara y ordenada

## ⚠️ Notas Importantes

### Sobre el Web Scraping

- Los scrapers están configurados para supermercados argentinos
- Algunos supermercados pueden tener datos simulados (Changomas, Diarco) ya que sus APIs no están públicamente disponibles
- Los scrapers pueden dejar de funcionar si los supermercados cambian la estructura de sus sitios web
- Se recomienda actualizar los selectores CSS en `SupermarketApi.kt` si es necesario

### Limitaciones

- Requiere conexión a Internet para consultar precios
- Los precios pueden no estar actualizados en tiempo real
- Algunos productos pueden no estar disponibles en todos los supermercados
- El scraping puede ser lento dependiendo de la conexión

## 🔧 Personalización

### Agregar Nuevos Supermercados

1. Agrega el supermercado al enum en `model/Product.kt`:
```kotlin
enum class Supermarket(val displayName: String) {
    // ... existentes
    NUEVO_SUPER("Nuevo Supermercado")
}
```

2. Crea un scraper en `network/SupermarketApi.kt`:
```kotlin
class NuevoSuperScraper : SupermarketScraper {
    override suspend fun searchProduct(barcode: String): Price? {
        // Implementa la lógica de scraping
    }
}
```

3. Agrégalo a la lista en `PriceComparisonService`:
```kotlin
private val scrapers: List<SupermarketScraper> = listOf(
    // ... existentes
    NuevoSuperScraper()
)
```

## 🐛 Solución de Problemas

### La cámara no funciona
- Verifica que hayas otorgado permisos de cámara
- Reinicia la aplicación
- Verifica que tu dispositivo tenga una cámara funcional

### No se encuentran precios
- Verifica tu conexión a Internet
- El producto puede no estar disponible en línea
- Los supermercados pueden haber cambiado su estructura web

### Error al compilar
- Asegúrate de tener instalado Android SDK 34
- Ejecuta `./gradlew clean` y luego `./gradlew build`
- Verifica que tengas conexión a Internet para descargar dependencias

## 📄 Licencia

Este proyecto es de código abierto y está disponible para uso educativo y personal.

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Haz fork del proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📞 Soporte

Si encuentras algún problema o tienes preguntas, por favor abre un issue en el repositorio.

---

**Desarrollado con ❤️ usando Kotlin y Jetpack Compose**
