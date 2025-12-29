Continue = "Stop"

 = Split-Path -Parent System.Management.Automation.InvocationInfo.MyCommand.Path
 = "C:\Program Files\Java\jdk-24"

C:\Program Files\Java\jdk-24 = 

 = @(
    @{ Name = "config-server";       Path = "backend\\config-server";       Delay = 10 },
    @{ Name = "eureka-server";       Path = "backend\\eureka-server";       Delay = 15 },
    @{ Name = "user-service";        Path = "backend\\user-service";        Delay = 5 },
    @{ Name = "event-service";       Path = "backend\\event-service";       Delay = 5 },
    @{ Name = "booking-service";     Path = "backend\\booking-service";     Delay = 5 },
    @{ Name = "payment-service";     Path = "backend\\payment-service";     Delay = 5 },
    @{ Name = "notification-service";Path = "backend\\notification-service";Delay = 5 },
    @{ Name = "api-gateway";         Path = "backend\\api-gateway";         Delay = 10 }
)

Write-Host " Lancement des micro-services EventVerse..." -ForegroundColor Cyan

foreach ( in ) {
    Write-Host " " -ForegroundColor Green
     = "eventverse-"

    Start-Job -Name  -ScriptBlock {
        param(, )
        Set-Location 
        Set-Location 
        & "..\\..\\mvnw.cmd" spring-boot:run
    } -ArgumentList , .Path | Out-Null

    Start-Sleep -Seconds .Delay
}

Write-Host ""
Write-Host " Tous les services sont en cours de démarrage." -ForegroundColor Cyan
Write-Host ""
Write-Host " Commandes utiles:" -ForegroundColor Yellow
Write-Host "  Get-Job            # Liste les services" -ForegroundColor Yellow
Write-Host "  Receive-Job -Name eventverse-user-service -Keep" -ForegroundColor Yellow
Write-Host "  Stop-Job -Name eventverse-api-gateway" -ForegroundColor Yellow
Write-Host "  Remove-Job *       # Arrêter tous les services" -ForegroundColor Yellow
Write-Host ""
Write-Host " Interface web : http://localhost:8080" -ForegroundColor Yellow
Write-Host " Eureka : http://localhost:8761" -ForegroundColor Yellow
Write-Host ""
Write-Host " Astuce : exécuter 'Get-Job | ft Name,State' pour vérifier que tout est Running." -ForegroundColor Gray
