# Script pour vérifier la configuration email

Write-Host ""
Write-Host "╔════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║        Vérification Configuration Email Gmail         ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

$allOk = $true

# Vérifier les variables d'environnement
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  Vérification des variables d'environnement" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

$username = $env:MAIL_USERNAME
$password = $env:MAIL_PASSWORD

if ($username) {
    Write-Host "✅ MAIL_USERNAME = $username" -ForegroundColor Green
} else {
    Write-Host "❌ MAIL_USERNAME non défini" -ForegroundColor Red
    $allOk = $false
}

if ($password) {
    Write-Host "✅ MAIL_PASSWORD = ****** (défini)" -ForegroundColor Green
    if ($password.Length -lt 16) {
        Write-Host "⚠️  Attention : Le mot de passe semble trop court" -ForegroundColor Yellow
    }
} else {
    Write-Host "❌ MAIL_PASSWORD non défini" -ForegroundColor Red
    $allOk = $false
}

# Vérifier le fichier application-local.yml
Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  Vérification du fichier de configuration locale" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

$localConfigPath = "backend\notification-service\src\main\resources\application-local.yml"
if (Test-Path $localConfigPath) {
    Write-Host "✅ Fichier application-local.yml trouvé" -ForegroundColor Green
    $content = Get-Content $localConfigPath -Raw
    if ($content -match "username:\s*(.+)" -and $content -match "password:\s*(.+)") {
        Write-Host "✅ Configuration email présente dans le fichier" -ForegroundColor Green
    } else {
        Write-Host "⚠️  Configuration email incomplète dans le fichier" -ForegroundColor Yellow
    }
} else {
    Write-Host "ℹ️  Fichier application-local.yml non trouvé (optionnel)" -ForegroundColor Gray
    Write-Host "   Les variables d'environnement suffisent" -ForegroundColor Gray
}

# Vérifier application.yml
Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  Vérification de application.yml" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

$appConfigPath = "backend\notification-service\src\main\resources\application.yml"
if (Test-Path $appConfigPath) {
    $appContent = Get-Content $appConfigPath -Raw
    if ($appContent -match "smtp\.gmail\.com") {
        Write-Host "✅ Configuration SMTP Gmail trouvée" -ForegroundColor Green
    } else {
        Write-Host "⚠️  Configuration SMTP Gmail non trouvée" -ForegroundColor Yellow
    }
    if ($appContent -match '\$\{MAIL_USERNAME') {
        Write-Host "✅ Utilisation des variables d'environnement (recommandé)" -ForegroundColor Green
    } else {
        Write-Host "⚠️  Les variables d'environnement ne sont pas utilisées" -ForegroundColor Yellow
    }
} else {
    Write-Host "❌ Fichier application.yml non trouvé" -ForegroundColor Red
    $allOk = $false
}

# Résumé
Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  Résumé" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

if ($allOk) {
    Write-Host "✅ Configuration email OK !" -ForegroundColor Green
    Write-Host ""
    Write-Host "🚀 Vous pouvez démarrer le notification-service et tester l'envoi d'emails" -ForegroundColor Cyan
} else {
    Write-Host "❌ Configuration incomplète" -ForegroundColor Red
    Write-Host ""
    Write-Host "💡 Exécutez .\CONFIGURER-GMAIL-AUTO.ps1 pour configurer" -ForegroundColor Yellow
}

Write-Host ""

