@echo off
REM Script para compilar la aplicación Android en Windows
REM Comparador de Precios

echo ==========================================
echo   Compilador de APK - Comparador Precios
echo ==========================================
echo.

REM Verificar si existe gradlew.bat
if not exist "gradlew.bat" (
    echo Error: No se encuentra gradlew.bat
    echo Por favor, ejecuta este script desde el directorio raiz del proyecto
    pause
    exit /b 1
)

echo Limpiando compilaciones anteriores...
call gradlew.bat clean

echo.
echo Compilando APK debug...
call gradlew.bat assembleDebug

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacion exitosa!
    echo.
    echo El APK se encuentra en:
    echo    app\build\outputs\apk\debug\app-debug.apk
    echo.
    
    if exist "app\build\outputs\apk\debug\app-debug.apk" (
        echo Listo para instalar!
        echo.
        echo Para instalar en un dispositivo conectado:
        echo    adb install app\build\outputs\apk\debug\app-debug.apk
        echo.
        echo O copia el APK a tu telefono e instalalo manualmente.
    )
) else (
    echo.
    echo Error en la compilacion
    echo Revisa los mensajes de error arriba
    pause
    exit /b 1
)

echo.
pause
