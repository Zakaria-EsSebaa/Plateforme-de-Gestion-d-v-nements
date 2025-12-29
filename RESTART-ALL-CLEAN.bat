@echo off
title EventVerse - Restart Clean
color 0B

echo ========================================
echo   ARRET DE TOUS LES SERVICES
echo ========================================
echo.

taskkill /F /IM java.exe >nul 2>&1
timeout /t 5 /nobreak >nul

echo ========================================
echo   DEMARRAGE PROPRE
echo ========================================
echo.

cd /d "%~dp0"

echo [1/8] Config Server...
start "Config Server" cmd /k "cd backend\config-server && ..\..\mvnw spring-boot:run"
timeout /t 15 /nobreak >nul

echo [2/8] Eureka Server...
start "Eureka Server" cmd /k "cd backend\eureka-server && ..\..\mvnw spring-boot:run"
timeout /t 15 /nobreak >nul

echo [3/8] User Service...
start "User Service" cmd /k "cd backend\user-service && ..\..\mvnw spring-boot:run"
timeout /t 5 /nobreak >nul

echo [4/8] Event Service...
start "Event Service" cmd /k "cd backend\event-service && ..\..\mvnw spring-boot:run"
timeout /t 5 /nobreak >nul

echo [5/8] Booking Service...
start "Booking Service" cmd /k "cd backend\booking-service && ..\..\mvnw spring-boot:run"
timeout /t 5 /nobreak >nul

echo [6/8] Payment Service...
start "Payment Service" cmd /k "cd backend\payment-service && ..\..\mvnw spring-boot:run"
timeout /t 5 /nobreak >nul

echo [7/8] Notification Service...
start "Notification Service" cmd /k "cd backend\notification-service && ..\..\mvnw spring-boot:run"
timeout /t 5 /nobreak >nul

echo [8/8] API Gateway...
start "API Gateway" cmd /k "cd backend\api-gateway && ..\..\mvnw spring-boot:run"

echo.
echo ========================================
echo   TOUS LES SERVICES DEMARRENT
echo ========================================
echo.
echo Attendre 2-3 minutes.
echo Ouvrir : http://localhost:4200
echo.
pause




