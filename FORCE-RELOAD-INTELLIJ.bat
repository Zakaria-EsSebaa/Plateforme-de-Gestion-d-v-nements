@echo off
echo ========================================
echo   FORCER LE RECHARGEMENT MAVEN DANS INTELLIJ
echo ========================================
echo.

cd /d "%~dp0backend"

echo [1/4] Nettoyage Maven...
call ..\mvnw.cmd clean -q
if %errorlevel% neq 0 (
    echo ERREUR lors du nettoyage
    pause
    exit /b 1
)

echo [2/4] Installation des dependances...
call ..\mvnw.cmd install -DskipTests -q
if %errorlevel% neq 0 (
    echo ERREUR lors de l'installation
    pause
    exit /b 1
)

echo [3/4] Generation des fichiers IntelliJ IDEA...
call ..\mvnw.cmd idea:idea -q
if %errorlevel% neq 0 (
    echo ERREUR lors de la generation IntelliJ
    pause
    exit /b 1
)

echo [4/4] Mise a jour des timestamps...
powershell -Command "Get-ChildItem -Recurse -Filter '*.iml' | ForEach-Object { $_.LastWriteTime = Get-Date }"
powershell -Command "(Get-Item 'event-platform.ipr').LastWriteTime = Get-Date"
powershell -Command "(Get-Item 'pom.xml').LastWriteTime = Get-Date"

echo.
echo ========================================
echo   TERMINE !
echo ========================================
echo.
echo ACTIONS A EFFECTUER DANS INTELLIJ IDEA:
echo.
echo 1. File ^> Invalidate Caches... ^> Invalidate and Restart
echo    OU
echo 2. Clic droit sur 'backend' ^> Maven ^> Reload Project
echo.
pause



