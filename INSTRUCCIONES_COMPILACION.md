# 📱 Instrucciones para Compilar y Generar el APK

## Método 1: Usando Android Studio (Más Fácil)

### Paso 1: Instalar Android Studio
1. Descarga Android Studio desde: https://developer.android.com/studio
2. Instala Android Studio siguiendo el asistente de instalación
3. Durante la instalación, asegúrate de instalar:
   - Android SDK
   - Android SDK Platform
   - Android Virtual Device (opcional, para emulador)

### Paso 2: Abrir el Proyecto
1. Abre Android Studio
2. Selecciona **"Open"** o **"Open an Existing Project"**
3. Navega hasta la carpeta `/vercel/sandbox` y selecciónala
4. Haz clic en **"OK"**

### Paso 3: Sincronizar Gradle
1. Android Studio comenzará a sincronizar automáticamente
2. Espera a que aparezca el mensaje "Gradle sync finished" en la parte inferior
3. Si hay errores, haz clic en **"Sync Now"** o **"Try Again"**

### Paso 4: Generar el APK
1. En el menú superior, ve a **Build > Build Bundle(s) / APK(s) > Build APK(s)**
2. Espera a que termine la compilación (puede tomar varios minutos la primera vez)
3. Cuando termine, aparecerá una notificación con un enlace **"locate"**
4. Haz clic en **"locate"** para abrir la carpeta con el APK

**Ubicación del APK:**
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## Método 2: Usando Línea de Comandos (Avanzado)

### Requisitos Previos
- Java JDK 8 o superior instalado
- Android SDK instalado
- Variables de entorno configuradas (ANDROID_HOME)

### En Linux/Mac:

```bash
# Navegar al directorio del proyecto
cd /vercel/sandbox

# Dar permisos de ejecución al wrapper de Gradle (solo primera vez)
chmod +x gradlew

# Limpiar compilaciones anteriores (opcional)
./gradlew clean

# Compilar el APK debug
./gradlew assembleDebug

# El APK estará en:
# app/build/outputs/apk/debug/app-debug.apk
```

### En Windows:

```cmd
# Navegar al directorio del proyecto
cd C:\ruta\al\proyecto

# Compilar el APK debug
gradlew.bat assembleDebug

# El APK estará en:
# app\build\outputs\apk\debug\app-debug.apk
```

---

## Método 3: Generar APK Release (Firmado)

Para distribuir la aplicación, necesitas un APK firmado:

### Paso 1: Crear Keystore

```bash
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
```

### Paso 2: Configurar Firma en build.gradle.kts

Agrega en `app/build.gradle.kts`:

```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("my-release-key.jks")
            storePassword = "tu-password"
            keyAlias = "my-key-alias"
            keyPassword = "tu-password"
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

### Paso 3: Compilar Release

```bash
./gradlew assembleRelease
```

El APK firmado estará en:
```
app/build/outputs/apk/release/app-release.apk
```

---

## 🔧 Solución de Problemas Comunes

### Error: "SDK location not found"

**Solución:**
Crea un archivo `local.properties` en la raíz del proyecto con:

```properties
sdk.dir=/ruta/a/tu/Android/Sdk
```

En Windows:
```properties
sdk.dir=C\:\\Users\\TuUsuario\\AppData\\Local\\Android\\Sdk
```

En Mac:
```properties
sdk.dir=/Users/TuUsuario/Library/Android/sdk
```

En Linux:
```properties
sdk.dir=/home/TuUsuario/Android/Sdk
```

### Error: "Gradle sync failed"

**Solución:**
1. Verifica tu conexión a Internet
2. En Android Studio: **File > Invalidate Caches / Restart**
3. Elimina las carpetas `.gradle` y `build` del proyecto
4. Vuelve a sincronizar

### Error: "Java version incompatible"

**Solución:**
1. Instala JDK 11 o superior
2. En Android Studio: **File > Project Structure > SDK Location**
3. Configura el JDK correcto

### Error al compilar: "Out of memory"

**Solución:**
Edita `gradle.properties` y agrega:
```properties
org.gradle.jvmargs=-Xmx4096m -XX:MaxPermSize=1024m
```

---

## 📲 Instalar el APK en tu Dispositivo

### Opción 1: Desde Android Studio
1. Conecta tu dispositivo Android por USB
2. Habilita "Depuración USB" en las opciones de desarrollador
3. En Android Studio, haz clic en el botón **Run** (▶️)
4. Selecciona tu dispositivo de la lista

### Opción 2: Instalación Manual
1. Copia el archivo `app-debug.apk` a tu teléfono
2. En el teléfono, ve a **Configuración > Seguridad**
3. Habilita **"Orígenes desconocidos"** o **"Instalar apps desconocidas"**
4. Abre el archivo APK con un explorador de archivos
5. Toca **"Instalar"**

### Opción 3: Usando ADB (Android Debug Bridge)

```bash
# Instalar el APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Si ya está instalado, usa -r para reinstalar
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## 📊 Verificar la Compilación

Para verificar que el APK se compiló correctamente:

```bash
# Ver información del APK
aapt dump badging app/build/outputs/apk/debug/app-debug.apk

# Ver el tamaño del APK
ls -lh app/build/outputs/apk/debug/app-debug.apk
```

---

## 🎯 Comandos Útiles de Gradle

```bash
# Limpiar el proyecto
./gradlew clean

# Compilar sin ejecutar tests
./gradlew assembleDebug --no-build-cache

# Ver todas las tareas disponibles
./gradlew tasks

# Compilar con logs detallados
./gradlew assembleDebug --info

# Compilar y ejecutar tests
./gradlew build

# Instalar en dispositivo conectado
./gradlew installDebug
```

---

## 📝 Notas Importantes

1. **Primera compilación**: La primera vez puede tardar 5-10 minutos descargando dependencias
2. **Espacio en disco**: Asegúrate de tener al menos 5GB libres
3. **Conexión a Internet**: Necesaria para descargar dependencias de Gradle
4. **APK Debug vs Release**: 
   - Debug: Para pruebas, más grande, no optimizado
   - Release: Para distribución, optimizado, requiere firma

---

## ✅ Checklist de Compilación

- [ ] Android Studio instalado
- [ ] JDK 8+ instalado
- [ ] Android SDK instalado
- [ ] Proyecto abierto en Android Studio
- [ ] Gradle sincronizado correctamente
- [ ] Sin errores de compilación
- [ ] APK generado en `app/build/outputs/apk/debug/`
- [ ] APK instalado y funcionando en dispositivo

---

**¿Necesitas ayuda?** Revisa el archivo README.md para más información o abre un issue en el repositorio.
