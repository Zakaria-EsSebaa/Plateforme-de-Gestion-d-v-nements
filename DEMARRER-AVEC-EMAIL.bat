@echo off
echo ========================================
echo   Demarrage avec Configuration Email
echo ========================================
echo.

REM Vérifier si les variables sont définies
if "%MAIL_USERNAME%"=="" (
    echo ⚠️  Configuration email non detectee
    echo.
    echo Executant le script de configuration...
    echo.
    powershell -ExecutionPolicy Bypass -File "%~dp0CONFIGURER-GMAIL-AUTO.ps1"
    echo.
    echo Appuyez sur une touche pour continuer...
    pause >nul
)

echo ✅ Configuration email detectee
echo    Email: %MAIL_USERNAME%
echo.
echo Demarrage des services...
echo.

REM Démarrer les services (ajustez selon vos besoins)
start "Eureka Server" cmd /k "cd backend\eureka-server && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Config Server" cmd /k "cd backend\config-server && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Notification Service" cmd /k "cd backend\notification-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Booking Service" cmd /k "cd backend\booking-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Event Service" cmd /k "cd backend\event-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Payment Service" cmd /k "cd backend\payment-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "User Service" cmd /k "cd backend\user-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "API Gateway" cmd /k "cd backend\api-gateway && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

echo.
echo ✅ Tous les services sont en cours de demarrage
echo.
echo 💡 Les services demarrent dans des fenetres separees
echo    Vous pouvez maintenant creer une reservation et recevoir un email !
echo.

