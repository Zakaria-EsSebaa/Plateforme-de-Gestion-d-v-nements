@echo off
title Restart Frontend Angular
color 0E
echo.
echo ========================================
echo   REDEMARRAGE FRONTEND ANGULAR
echo ========================================
echo.

echo Arret de tous les serveurs Node.js...
taskkill /F /IM node.exe >nul 2>&1
timeout /t 2 /nobreak >nul

echo.
echo Nettoyage du cache Angular...
cd frontend
rmdir /S /Q .angular >nul 2>&1
rmdir /S /Q dist >nul 2>&1

echo.
echo Demarrage du serveur Angular...
start "Frontend Angular" cmd /k "npm start"

echo.
echo ========================================
echo   Frontend en cours de demarrage
echo ========================================
echo.
echo Attendre que tu voies: "Compiled successfully"
echo Puis ouvre le navigateur sur http://localhost:4200
echo et fais Ctrl+F5 pour forcer le rechargement.
echo.
pause


