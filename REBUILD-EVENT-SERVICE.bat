@echo off
title Rebuild Event Service
color 0C
echo.
echo ============================================
echo   RECOMPILATION COMPLETE EVENT SERVICE
echo ============================================
echo.

echo [1/4] Arret de tous les services Java...
taskkill /F /IM java.exe >nul 2>&1
timeout /t 3 /nobreak >nul

echo.
echo [2/4] Nettoyage complet...
cd backend\event-service
..\..\mvnw.cmd clean

echo.
echo [3/4] Recompilation...
..\..\mvnw.cmd compile

echo.
echo [4/4] Demarrage du service...
start "Event Service (REBUILT)" cmd /k "..\..\mvnw spring-boot:run"

echo.
echo ============================================
echo   Event Service en cours de demarrage
echo ============================================
echo.
echo ATTENDS 40 secondes jusqu'a voir:
echo "Started EventServiceApplication"
echo.
echo Puis teste Modifier/Supprimer.
echo.
pause


