# 🚀 Guía Rápida - Comparador de Precios

## ¿Qué es esta aplicación?

Una app Android que escanea códigos de barras de productos y compara precios entre supermercados argentinos (Día, Carrefour, Changomas, Diarco, Makro, etc.).

## 📱 Para Usuarios

### Cómo usar la app:

1. **Instala el APK** en tu teléfono Android
2. **Abre la aplicación**
3. **Toca "Escanear Código de Barras"**
4. **Otorga permiso de cámara** cuando se solicite
5. **Apunta la cámara** al código de barras del producto
6. **¡Listo!** Verás los precios comparados

### Características:
- ✅ Escaneo automático de códigos de barras
- ✅ Comparación de precios en tiempo real
- ✅ Identifica el mejor precio
- ✅ Opción de entrada manual de código
- ✅ Interfaz moderna y fácil de usar

## 👨‍💻 Para Desarrolladores

### Compilar el APK:

**Opción más fácil - Android Studio:**
1. Abre el proyecto en Android Studio
2. Espera a que sincronice Gradle
3. Ve a: **Build > Build Bundle(s) / APK(s) > Build APK(s)**
4. El APK estará en: `app/build/outputs/apk/debug/app-debug.apk`

**Opción línea de comandos:**
```bash
./gradlew assembleDebug
```

### Requisitos:
- Android Studio Hedgehog o superior
- JDK 8+
- Android SDK 34
- Conexión a Internet (para dependencias)

### Estructura del proyecto:
```
📁 app/src/main/
  ├── 📁 java/com/pricecompare/scanner/
  │   ├── 📁 model/          # Modelos de datos
  │   ├── 📁 network/        # APIs y scraping
  │   ├── 📁 viewmodel/      # Lógica de negocio
  │   ├── 📁 ui/             # Interfaz de usuario
  │   └── MainActivity.kt
  ├── 📁 res/                # Recursos (layouts, strings, etc.)
  └── AndroidManifest.xml
```

## 🔧 Tecnologías Usadas

- **Kotlin** - Lenguaje de programación
- **Jetpack Compose** - UI moderna
- **CameraX** - Acceso a la cámara
- **ML Kit** - Escaneo de códigos de barras
- **Jsoup** - Web scraping
- **Coroutines** - Programación asíncrona
- **Material Design 3** - Diseño moderno

## 📖 Documentación Completa

- **README.md** - Documentación completa del proyecto
- **INSTRUCCIONES_COMPILACION.md** - Guía detallada de compilación
- Este archivo - Guía rápida

## ⚠️ Notas Importantes

1. **Requiere Internet**: Para consultar precios en línea
2. **Permisos**: Necesita acceso a cámara e Internet
3. **Web Scraping**: Algunos supermercados usan datos simulados
4. **Actualización**: Los scrapers pueden necesitar actualizarse si los sitios cambian

## 🎯 Próximos Pasos

### Si eres usuario:
1. Instala el APK
2. Usa la app para comparar precios
3. ¡Ahorra dinero! 💰

### Si eres desarrollador:
1. Lee el README.md completo
2. Compila el proyecto
3. Personaliza los scrapers según necesites
4. Agrega más supermercados
5. Contribuye al proyecto

## 🐛 ¿Problemas?

- **No escanea**: Verifica permisos de cámara
- **No encuentra precios**: Verifica conexión a Internet
- **Error al compilar**: Lee INSTRUCCIONES_COMPILACION.md

## 📞 Contacto y Soporte

Para reportar bugs o solicitar features, abre un issue en el repositorio.

---

**¡Disfruta comparando precios y ahorrando dinero! 🛒💰**
