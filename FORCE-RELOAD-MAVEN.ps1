# Script pour forcer le rechargement du projet Maven
# Ce script régénère les métadonnées Maven pour que l'IDE détecte les changements

Write-Host "🔄 Forçage du rechargement Maven..." -ForegroundColor Cyan

# Aller dans le répertoire backend
Set-Location -Path "backend"

# Nettoyer et régénérer les métadonnées Maven
Write-Host "`n📦 Nettoyage du projet..." -ForegroundColor Yellow
& "..\mvnw.cmd" clean

Write-Host "`n📥 Téléchargement des dépendances..." -ForegroundColor Yellow
& "..\mvnw.cmd" dependency:resolve -U

Write-Host "`n🔨 Compilation du projet..." -ForegroundColor Yellow
& "..\mvnw.cmd" compile -DskipTests

Write-Host "`n✅ Métadonnées Maven régénérées!" -ForegroundColor Green
Write-Host "`n📝 Instructions pour IntelliJ IDEA:" -ForegroundColor Cyan
Write-Host "   1. Clic droit sur 'backend' dans l'explorateur" -ForegroundColor White
Write-Host "   2. Maven → Reload Project" -ForegroundColor White
Write-Host "   OU" -ForegroundColor White
Write-Host "   3. View → Tool Windows → Maven" -ForegroundColor White
Write-Host "   4. Cliquer sur l'icône ↻ (Reload All Maven Projects)" -ForegroundColor White

Set-Location -Path ".."

