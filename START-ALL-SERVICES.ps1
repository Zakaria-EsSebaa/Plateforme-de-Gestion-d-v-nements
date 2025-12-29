# Script de démarrage complet EventVerse
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  DEMARRAGE EVENTVERSE" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# 1. Vérifier et démarrer MySQL
Write-Host "[1/3] Vérification de MySQL..." -ForegroundColor Green
$mysqlService = Get-Service -Name "MySQL80" -ErrorAction SilentlyContinue
if ($mysqlService) {
    if ($mysqlService.Status -ne "Running") {
        Write-Host "Démarrage de MySQL..." -ForegroundColor Yellow
        Start-Service -Name "MySQL80" -ErrorAction SilentlyContinue
        Start-Sleep -Seconds 5
    }
    Write-Host "✓ MySQL est démarré" -ForegroundColor Green
} else {
    Write-Host "⚠ MySQL80 non trouvé - tentative avec MySQL..." -ForegroundColor Yellow
    $mysqlService = Get-Service -Name "MySQL" -ErrorAction SilentlyContinue
    if ($mysqlService -and $mysqlService.Status -ne "Running") {
        Start-Service -Name "MySQL" -ErrorAction SilentlyContinue
    }
}

# 2. (Optionnel) Vérification de la base de données - supprimée pour simplifier le script

# 3. Démarrer les microservices
Write-Host ""
Write-Host "[3/3] Démarrage des 8 microservices..." -ForegroundColor Green
Write-Host ""

$services = @(
    @{Name="Config Server"; Port=8888; Path="backend\config-server"; Delay=0},
    @{Name="Eureka Server"; Port=8761; Path="backend\eureka-server"; Delay=15},
    @{Name="User Service"; Port=8091; Path="backend\user-service"; Delay=30},
    @{Name="Event Service"; Port=8092; Path="backend\event-service"; Delay=35},
    @{Name="Booking Service"; Port=8093; Path="backend\booking-service"; Delay=40},
    @{Name="Payment Service"; Port=8094; Path="backend\payment-service"; Delay=45},
    @{Name="Notification Service"; Port=8095; Path="backend\notification-service"; Delay=50},
    @{Name="API Gateway"; Port=8080; Path="backend\api-gateway"; Delay=55}
)

foreach ($service in $services) {
    Write-Host "► Lancement de $($service.Name) (port $($service.Port))..." -ForegroundColor Cyan
    
    $delayCmd = if ($service.Delay -gt 0) { "timeout /t $($service.Delay) /nobreak >nul && " } else { "" }
    
    $cmd = @"
cmd /c "title $($service.Name) && cd /d `"$PSScriptRoot\$($service.Path)`" && $delayCmd..\..\mvnw.cmd spring-boot:run"
"@
    
    Start-Process powershell -ArgumentList "-NoExit", "-Command", $cmd -WindowStyle Normal
    Start-Sleep -Milliseconds 500
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "✓ Tous les services sont en cours de démarrage" -ForegroundColor Green
Write-Host ""
Write-Host "Veuillez patienter 2-3 minutes pour que tous les services démarrent." -ForegroundColor Yellow
Write-Host ""
Write-Host "URLs importantes :" -ForegroundColor Cyan
Write-Host "  • Frontend Angular : http://localhost:4200" -ForegroundColor White
Write-Host "  • API Gateway : http://localhost:8080" -ForegroundColor White
Write-Host "  • Eureka Dashboard : http://localhost:8761" -ForegroundColor White
Write-Host ""
Write-Host "Appuyez sur une touche pour fermer cette fenêtre..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

