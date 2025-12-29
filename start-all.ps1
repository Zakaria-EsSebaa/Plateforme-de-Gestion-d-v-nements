# EventVerse - Script de démarrage complet
# Execute ce script depuis PowerShell pour lancer tous les services

$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"
$rootDir = "C:\Users\MSI\Downloads\JEE"

Write-Host "🚀 Démarrage de la plateforme EventVerse..." -ForegroundColor Cyan
Write-Host ""

# Config Server
Write-Host "▶ Lancement Config Server (port 8888)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\config-server; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 15

# Eureka Server
Write-Host "▶ Lancement Eureka Server (port 8761)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\eureka-server; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 20

# User Service
Write-Host "▶ Lancement User Service (port 8091)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\user-service; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 10

# Event Service
Write-Host "▶ Lancement Event Service (port 8092)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\event-service; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 10

# Booking Service
Write-Host "▶ Lancement Booking Service (port 8093)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\booking-service; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 10

# Payment Service
Write-Host "▶ Lancement Payment Service (port 8094)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\payment-service; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 10

# Notification Service
Write-Host "▶ Lancement Notification Service (port 8095)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\notification-service; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 10

# API Gateway
Write-Host "▶ Lancement API Gateway (port 8080)..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $rootDir\backend\api-gateway; ..\..\mvnw.cmd spring-boot:run"
Start-Sleep -Seconds 15

Write-Host ""
Write-Host "✅ Tous les services sont en cours de démarrage !" -ForegroundColor Cyan
Write-Host ""
Write-Host "🌐 Interface web : http://localhost:8080" -ForegroundColor Yellow
Write-Host "📊 Eureka Dashboard : http://localhost:8761" -ForegroundColor Yellow
Write-Host ""
Write-Host "⚠️  Assurez-vous que MySQL est démarré avec la base 'jee'" -ForegroundColor Magenta
Write-Host ""
Write-Host "Pour arrêter : fermez toutes les fenêtres PowerShell ouvertes" -ForegroundColor Gray








