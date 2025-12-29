@echo off
REM EventVerse - Script de demarrage backend
REM Execute ce fichier .bat pour lancer tous les micro-services

echo ========================================
echo   EventVerse - Demarrage Backend
echo ========================================
echo.

set JAVA_HOME=C:\Program Files\Java\jdk-24
set ROOT_DIR=%~dp0

echo [1/8] Demarrage Config Server (port 8888)...
start "Config Server" cmd /k "cd /d %ROOT_DIR%backend\config-server && ..\..\mvnw.cmd spring-boot:run"
timeout /t 15 /nobreak >nul

echo [2/8] Demarrage Eureka Server (port 8761)...
start "Eureka Server" cmd /k "cd /d %ROOT_DIR%backend\eureka-server && ..\..\mvnw.cmd spring-boot:run"
timeout /t 20 /nobreak >nul

echo [3/8] Demarrage User Service (port 8091)...
start "User Service" cmd /k "cd /d %ROOT_DIR%backend\user-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 10 /nobreak >nul

echo [4/8] Demarrage Event Service (port 8092)...
start "Event Service" cmd /k "cd /d %ROOT_DIR%backend\event-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 10 /nobreak >nul

echo [5/8] Demarrage Booking Service (port 8093)...
start "Booking Service" cmd /k "cd /d %ROOT_DIR%backend\booking-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 10 /nobreak >nul

echo [6/8] Demarrage Payment Service (port 8094)...
start "Payment Service" cmd /k "cd /d %ROOT_DIR%backend\payment-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 10 /nobreak >nul

echo [7/8] Demarrage Notification Service (port 8095)...
start "Notification Service" cmd /k "cd /d %ROOT_DIR%backend\notification-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 10 /nobreak >nul

echo [8/8] Demarrage API Gateway (port 8080)...
start "API Gateway" cmd /k "cd /d %ROOT_DIR%backend\api-gateway && ..\..\mvnw.cmd spring-boot:run"

echo.
echo ========================================
echo   Tous les services sont en cours de demarrage !
echo ========================================
echo.
echo Interface web : http://localhost:8080
echo Eureka Dashboard : http://localhost:8761
echo.
echo Pour arreter : fermez toutes les fenetres CMD ouvertes
echo.
pause








