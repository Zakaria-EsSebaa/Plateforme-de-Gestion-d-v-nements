@echo off
echo ========================================
echo Redemarrage des services pour CORS
echo ========================================
echo.
echo ATTENTION: Assurez-vous que tous les services sont arretes avant de continuer
echo.
pause

echo.
echo Redemarrage de l'API Gateway (port 8080)...
start "API Gateway" cmd /k "cd backend\api-gateway && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo Redemarrage du User Service (port 8093)...
start "User Service" cmd /k "cd backend\user-service && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo Redemarrage du Booking Service (port 8094)...
start "Booking Service" cmd /k "cd backend\booking-service && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo Redemarrage du Payment Service...
start "Payment Service" cmd /k "cd backend\payment-service && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo Redemarrage du Notification Service...
start "Notification Service" cmd /k "cd backend\notification-service && mvn spring-boot:run"

echo.
echo ========================================
echo Tous les services sont en cours de demarrage
echo ========================================
echo.
echo Attendez que tous les services soient demarres avant de tester
echo.

