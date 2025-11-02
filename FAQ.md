# ❓ Preguntas Frecuentes (FAQ)

## 📱 Sobre la Aplicación

### ¿Qué hace esta aplicación?
Escanea códigos de barras de productos y compara precios entre diferentes supermercados argentinos en tiempo real.

### ¿Qué supermercados están incluidos?
- Supermercados Día
- Carrefour
- Changomas
- Diarco
- Makro
- Y es fácil agregar más

### ¿Es gratis?
Sí, es completamente gratuita y de código abierto.

### ¿Funciona sin Internet?
No, necesita conexión a Internet para consultar los precios en línea.

### ¿Los precios son en tiempo real?
Los precios se consultan en el momento del escaneo, pero dependen de la actualización de los sitios web de los supermercados.

---

## 🔧 Compilación e Instalación

### ¿Cómo compilo el APK?
**Opción 1 (Fácil):** Usa Android Studio
1. Abre el proyecto en Android Studio
2. Build > Build APK

**Opción 2 (Línea de comandos):**
```bash
./gradlew assembleDebug
```

Ver **INSTRUCCIONES_COMPILACION.md** para más detalles.

### ¿Necesito Android Studio?
Sí, es la forma más fácil. Aunque también puedes compilar desde línea de comandos si tienes el Android SDK instalado.

### ¿Dónde está el APK después de compilar?
```
app/build/outputs/apk/debug/app-debug.apk
```

### ¿Cuánto tarda la primera compilación?
Entre 5-10 minutos, ya que debe descargar todas las dependencias. Las siguientes compilaciones son más rápidas.

### Error: "SDK location not found"
Crea un archivo `local.properties` con:
```properties
sdk.dir=/ruta/a/tu/Android/Sdk
```

### ¿Cómo instalo el APK en mi teléfono?
1. Copia el APK a tu teléfono
2. Habilita "Instalar apps desconocidas" en Configuración
3. Abre el APK y toca "Instalar"

---

## 📷 Uso de la Aplicación

### ¿Cómo escaneo un código de barras?
1. Abre la app
2. Toca "Escanear Código de Barras"
3. Otorga permiso de cámara
4. Apunta la cámara al código de barras

### La cámara no funciona
- Verifica que hayas otorgado permisos de cámara
- Ve a Configuración > Apps > Comparador de Precios > Permisos
- Activa el permiso de cámara

### ¿Puedo ingresar el código manualmente?
Sí, en la pantalla principal hay un botón "Ingresar Manualmente".

### No encuentra precios para mi producto
Posibles razones:
- El producto no está disponible en línea
- El código de barras no es válido
- Los supermercados cambiaron su estructura web
- No hay conexión a Internet

### ¿Qué tipos de códigos de barras soporta?
- EAN-13 (más común en Argentina)
- UPC
- Códigos de producto estándar

---

## 🛠️ Desarrollo y Personalización

### ¿Cómo agrego más supermercados?
Ver la guía completa en **COMO_AGREGAR_SUPERMERCADOS.md**

Resumen:
1. Agregar al enum `Supermarket`
2. Crear clase scraper
3. Registrar en `PriceComparisonService`

### ¿Puedo cambiar los colores de la app?
Sí, edita los archivos en:
```
app/src/main/java/com/pricecompare/scanner/ui/theme/
```

### ¿Cómo funciona el web scraping?
La app hace peticiones HTTP a los sitios web de los supermercados y extrae los precios usando Jsoup para parsear el HTML.

### ¿Es legal el web scraping?
Depende de los términos de servicio de cada sitio. Esta app es para uso educativo y personal. Verifica los términos antes de usar en producción.

### ¿Puedo usar APIs en lugar de scraping?
Sí, si el supermercado tiene una API pública, puedes modificar el scraper para usar la API en lugar de scraping.

### ¿Cómo actualizo los scrapers si un sitio cambia?
Edita el archivo `SupermarketApi.kt` y actualiza los selectores CSS del scraper correspondiente.

---

## 🐛 Problemas Comunes

### Error al compilar: "Gradle sync failed"
**Solución:**
1. File > Invalidate Caches / Restart
2. Elimina carpetas `.gradle` y `build`
3. Vuelve a sincronizar

### Error: "Out of memory"
**Solución:**
Edita `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m
```

### La app se cierra al abrir la cámara
**Solución:**
- Verifica permisos de cámara
- Reinicia el dispositivo
- Reinstala la app

### Los precios no se actualizan
**Solución:**
- Verifica conexión a Internet
- Los scrapers pueden necesitar actualización
- Algunos supermercados pueden estar temporalmente no disponibles

### Error: "Unable to resolve dependency"
**Solución:**
- Verifica conexión a Internet
- Sincroniza Gradle nuevamente
- Limpia el proyecto: `./gradlew clean`

---

## 📊 Rendimiento

### ¿Por qué tarda en buscar precios?
Porque hace consultas a múltiples sitios web en paralelo. Cada sitio puede tardar hasta 10 segundos.

### ¿Puedo hacer más rápida la búsqueda?
Sí, puedes reducir el timeout en `SupermarketApi.kt`:
```kotlin
.connectTimeout(5, TimeUnit.SECONDS)  // Reducir de 10 a 5
```

### ¿Cuánta batería consume?
El uso de la cámara consume batería, pero solo mientras escaneas. Una vez obtenidos los resultados, el consumo es mínimo.

### ¿Cuántos datos móviles usa?
Muy pocos. Cada búsqueda consume aproximadamente 100-500 KB dependiendo de los sitios consultados.

---

## 🔒 Seguridad y Privacidad

### ¿La app recopila mis datos?
No. La app no recopila ni almacena información personal.

### ¿Qué permisos necesita?
- **Cámara**: Para escanear códigos de barras
- **Internet**: Para consultar precios
- **Estado de red**: Para verificar conectividad

### ¿Es segura la app?
Sí, el código es abierto y puedes revisarlo. No hay código malicioso.

### ¿Guarda mi historial de búsquedas?
Actualmente solo en memoria durante la sesión. No se persiste en disco.

---

## 🚀 Características Futuras

### ¿Qué funcionalidades se pueden agregar?

**Posibles mejoras:**
- 📊 Gráficos de evolución de precios
- 🔔 Alertas de precio
- 💾 Historial persistente
- 📍 Precios por ubicación geográfica
- 🛒 Lista de compras
- 📱 Widget de pantalla principal
- 🔍 Búsqueda por nombre de producto
- 📸 Reconocimiento de productos por foto
- 💰 Calculadora de ahorro
- 🏪 Más supermercados

### ¿Puedo contribuir al proyecto?
¡Sí! Las contribuciones son bienvenidas:
1. Fork del repositorio
2. Crea una rama para tu feature
3. Haz commit de tus cambios
4. Abre un Pull Request

---

## 📱 Compatibilidad

### ¿En qué versiones de Android funciona?
- **Mínimo**: Android 7.0 (API 24)
- **Recomendado**: Android 10 o superior
- **Target**: Android 14 (API 34)

### ¿Funciona en tablets?
Sí, la interfaz es responsive y se adapta a diferentes tamaños de pantalla.

### ¿Hay versión para iOS?
No actualmente. Es una app nativa de Android.

### ¿Funciona en emulador?
Sí, pero necesitas un emulador con soporte de cámara o usar imágenes de códigos de barras.

---

## 📖 Documentación

### ¿Dónde encuentro más información?

**Documentación disponible:**
- **README.md** - Documentación completa
- **INSTRUCCIONES_COMPILACION.md** - Guía de compilación
- **GUIA_RAPIDA.md** - Inicio rápido
- **COMO_AGREGAR_SUPERMERCADOS.md** - Tutorial de extensión
- **RESUMEN_PROYECTO.md** - Resumen del proyecto
- **ESTRUCTURA_PROYECTO.txt** - Estructura visual
- **FAQ.md** - Este archivo

### ¿Hay tutoriales en video?
Actualmente no, pero la documentación escrita es muy completa.

### ¿Dónde reporto bugs?
Abre un issue en el repositorio del proyecto.

---

## 💡 Tips y Trucos

### Para mejores resultados al escanear:
- ✅ Buena iluminación
- ✅ Mantén el código de barras centrado
- ✅ Distancia de 10-20 cm
- ✅ Código de barras limpio y sin arrugas

### Para desarrollo:
- 🔧 Usa Android Studio Logcat para debugging
- 🔧 Habilita "Don't keep activities" para probar estados
- 🔧 Usa emulador con Google Play para ML Kit
- 🔧 Prueba con códigos de barras reales

### Para compilación más rápida:
- ⚡ Usa `--offline` si ya descargaste dependencias
- ⚡ Habilita Gradle daemon
- ⚡ Aumenta memoria heap de Gradle
- ⚡ Usa SSD para el proyecto

---

## 🎓 Recursos de Aprendizaje

### Para aprender más sobre las tecnologías usadas:

**Kotlin:**
- https://kotlinlang.org/docs/home.html

**Jetpack Compose:**
- https://developer.android.com/jetpack/compose

**CameraX:**
- https://developer.android.com/training/camerax

**ML Kit:**
- https://developers.google.com/ml-kit

**Jsoup:**
- https://jsoup.org/

---

## 📞 Soporte

### ¿Necesitas ayuda?

1. **Lee la documentación** - La mayoría de preguntas están respondidas
2. **Revisa este FAQ** - Problemas comunes y soluciones
3. **Busca en issues** - Puede que alguien ya haya tenido el mismo problema
4. **Abre un issue** - Si no encuentras solución

---

## ✅ Checklist de Verificación

### Antes de compilar:
- [ ] Android Studio instalado
- [ ] JDK 8+ instalado
- [ ] Android SDK configurado
- [ ] Conexión a Internet activa
- [ ] Espacio en disco suficiente (5GB+)

### Antes de instalar:
- [ ] APK compilado exitosamente
- [ ] Dispositivo Android disponible
- [ ] Instalación de fuentes desconocidas habilitada
- [ ] Espacio en dispositivo suficiente (50MB+)

### Antes de usar:
- [ ] App instalada correctamente
- [ ] Permisos de cámara otorgados
- [ ] Conexión a Internet activa
- [ ] Código de barras válido disponible

---

**¿No encontraste tu pregunta?** Abre un issue en el repositorio o consulta la documentación completa en README.md

---

**Última actualización:** Noviembre 2025
