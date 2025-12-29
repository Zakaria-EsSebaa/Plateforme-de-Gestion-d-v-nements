@echo off
cd /d "%~dp0"

echo Arret de tous les services Java...
taskkill /F /IM java.exe >nul 2>&1
timeout /t 5 /nobreak >nul

echo.
echo Demarrage des 8 services...
echo.

start "1-Config" cmd /k "cd backend\config-server && ..\..\mvnw.cmd spring-boot:run"
timeout /t 20 /nobreak

start "2-Eureka" cmd /k "cd backend\eureka-server && ..\..\mvnw.cmd spring-boot:run"
timeout /t 20 /nobreak

start "3-User" cmd /k "cd backend\user-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 5 /nobreak

start "4-Event" cmd /k "cd backend\event-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 5 /nobreak

start "5-Booking" cmd /k "cd backend\booking-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 5 /nobreak

start "6-Payment" cmd /k "cd backend\payment-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 5 /nobreak

start "7-Notification" cmd /k "cd backend\notification-service && ..\..\mvnw.cmd spring-boot:run"
timeout /t 5 /nobreak

start "8-Gateway" cmd /k "cd backend\api-gateway && ..\..\mvnw.cmd spring-boot:run"

echo.
echo 8 fenetres ouvertes. Attendre 3 min.
echo Ouvrir : http://localhost:4200
pause




