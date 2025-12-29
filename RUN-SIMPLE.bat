@echo off
REM EventVerse - Demarrage simplifie (version robuste)
REM Ce script lance tous les services sans attendre

setlocal
set JAVA_HOME=C:\Program Files\Java\jdk-24
set MAVEN_OPTS=-Xmx512m

echo.
echo ========================================
echo   EventVerse - Demarrage Backend
echo ========================================
echo.

cd /d "%~dp0"

echo Demarrage Config Server...
start "Config-Server" cmd /c "cd backend\config-server && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage Eureka Server...
start "Eureka-Server" cmd /c "cd backend\eureka-server && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage User Service...
start "User-Service" cmd /c "cd backend\user-service && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage Event Service...
start "Event-Service" cmd /c "cd backend\event-service && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage Booking Service...
start "Booking-Service" cmd /c "cd backend\booking-service && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage Payment Service...
start "Payment-Service" cmd /c "cd backend\payment-service && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage Notification Service...
start "Notification-Service" cmd /c "cd backend\notification-service && ..\..\mvnw.cmd spring-boot:run"

echo Demarrage API Gateway...
start "API-Gateway" cmd /c "cd backend\api-gateway && ..\..\mvnw.cmd spring-boot:run"

echo.
echo ========================================
echo   Tous les services sont en cours de demarrage
echo ========================================
echo.
echo Patientez 2-3 minutes pour que tous les services demarrent
echo.
echo Interface web : http://localhost:8080
echo Eureka Dashboard : http://localhost:8761
echo.
echo Appuyez sur une touche pour fermer cette fenetre...
pause >nul








