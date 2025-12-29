# Script pour forcer le rechargement du projet Maven dans IntelliJ IDEA
# Ce script génère les fichiers .iml et met à jour les métadonnées Maven

Write-Host "🔄 Forçage du rechargement Maven pour IntelliJ IDEA..." -ForegroundColor Cyan

# Aller dans le répertoire backend
Set-Location "C:\Users\MSI\Downloads\JEE\backend"

# Nettoyer les anciens fichiers IDE
Write-Host "`n📁 Nettoyage des fichiers IDE..." -ForegroundColor Yellow
if (Test-Path ".idea") {
    Remove-Item -Recurse -Force ".idea\*.iml" -ErrorAction SilentlyContinue
    Write-Host "   ✓ Fichiers .iml supprimés" -ForegroundColor Green
}

# Générer les métadonnées Maven
Write-Host "`n🔨 Génération des métadonnées Maven..." -ForegroundColor Yellow
& "..\mvnw.cmd" clean install -DskipTests -q
if ($LASTEXITCODE -eq 0) {
    Write-Host "   ✓ Build Maven réussi" -ForegroundColor Green
} else {
    Write-Host "   ✗ Erreur lors du build Maven" -ForegroundColor Red
    exit 1
}

# Générer les fichiers de projet Eclipse (utilisés par IntelliJ)
Write-Host "`n📝 Génération des fichiers de projet..." -ForegroundColor Yellow
& "..\mvnw.cmd" eclipse:eclipse -q
if ($LASTEXITCODE -eq 0) {
    Write-Host "   ✓ Fichiers Eclipse générés" -ForegroundColor Green
} else {
    Write-Host "   ⚠ Génération Eclipse échouée (non critique)" -ForegroundColor Yellow
}

Write-Host "`n✅ Terminé !" -ForegroundColor Green
Write-Host "`n📋 Actions à effectuer dans IntelliJ IDEA :" -ForegroundColor Cyan
Write-Host "   1. File → Invalidate Caches... → Invalidate and Restart" -ForegroundColor White
Write-Host "   2. Après le redémarrage : clic droit sur 'backend' → Maven → Reload Project" -ForegroundColor White
Write-Host "`n"



