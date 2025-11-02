#!/bin/bash

# Script para compilar la aplicación Android
# Comparador de Precios

echo "=========================================="
echo "  Compilador de APK - Comparador Precios"
echo "=========================================="
echo ""

# Verificar si existe gradlew
if [ ! -f "./gradlew" ]; then
    echo "❌ Error: No se encuentra gradlew"
    echo "Por favor, ejecuta este script desde el directorio raíz del proyecto"
    exit 1
fi

# Dar permisos de ejecución a gradlew
chmod +x gradlew

echo "🔧 Limpiando compilaciones anteriores..."
./gradlew clean

echo ""
echo "📦 Compilando APK debug..."
./gradlew assembleDebug

# Verificar si la compilación fue exitosa
if [ $? -eq 0 ]; then
    echo ""
    echo "✅ ¡Compilación exitosa!"
    echo ""
    echo "📱 El APK se encuentra en:"
    echo "   app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    
    # Verificar si existe el APK
    if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
        APK_SIZE=$(du -h app/build/outputs/apk/debug/app-debug.apk | cut -f1)
        echo "📊 Tamaño del APK: $APK_SIZE"
        echo ""
        echo "🎉 ¡Listo para instalar!"
        echo ""
        echo "Para instalar en un dispositivo conectado:"
        echo "   adb install app/build/outputs/apk/debug/app-debug.apk"
        echo ""
        echo "O copia el APK a tu teléfono e instálalo manualmente."
    fi
else
    echo ""
    echo "❌ Error en la compilación"
    echo "Revisa los mensajes de error arriba"
    exit 1
fi
