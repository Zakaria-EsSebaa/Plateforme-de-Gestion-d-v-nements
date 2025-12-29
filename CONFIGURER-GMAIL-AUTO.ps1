# Script PowerShell AUTOMATIQUE pour configurer Gmail
# Ce script fait TOUT automatiquement, vous n'avez qu'à entrer vos identifiants

Write-Host ""
Write-Host "╔════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║   Configuration Gmail AUTOMATIQUE pour EventVerse    ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

# Vérifier si les variables sont déjà définies
$existingUsername = $env:MAIL_USERNAME
$existingPassword = $env:MAIL_PASSWORD

if ($existingUsername -and $existingPassword) {
    Write-Host "✅ Configuration existante détectée :" -ForegroundColor Green
    Write-Host "   Email : $existingUsername" -ForegroundColor Gray
    Write-Host "   Mot de passe : ******" -ForegroundColor Gray
    Write-Host ""
    $useExisting = Read-Host "Voulez-vous utiliser cette configuration ? (O/N)"
    if ($useExisting -eq "O" -or $useExisting -eq "o") {
        Write-Host "✅ Utilisation de la configuration existante" -ForegroundColor Green
        Write-Host ""
        Write-Host "🚀 Vous pouvez démarrer le notification-service maintenant !" -ForegroundColor Cyan
        exit 0
    }
}

Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  ÉTAPE 1 : Créer un mot de passe d'application Gmail" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""
Write-Host "📋 Instructions rapides :" -ForegroundColor Cyan
Write-Host "   1. Ouvrez ce lien dans votre navigateur :" -ForegroundColor White
Write-Host "      https://myaccount.google.com/apppasswords" -ForegroundColor Green
Write-Host ""
Write-Host "   2. Sélectionnez :" -ForegroundColor White
Write-Host "      - Application : Mail" -ForegroundColor Gray
Write-Host "      - Appareil : Autre (nom personnalisé) → Tapez 'EventVerse'" -ForegroundColor Gray
Write-Host ""
Write-Host "   3. Cliquez sur 'Générer'" -ForegroundColor White
Write-Host "   4. Copiez le mot de passe de 16 caractères" -ForegroundColor White
Write-Host ""
Write-Host "⚠️  IMPORTANT : Utilisez un MOT DE PASSE D'APPLICATION" -ForegroundColor Yellow
Write-Host "   Pas votre mot de passe Gmail normal !" -ForegroundColor Yellow
Write-Host ""

# Attendre que l'utilisateur ait créé le mot de passe
$ready = Read-Host "Avez-vous créé le mot de passe d'application ? (O/N)"
if ($ready -ne "O" -and $ready -ne "o") {
    Write-Host ""
    Write-Host "❌ Veuillez créer le mot de passe d'application d'abord." -ForegroundColor Red
    Write-Host "   Relancez ce script après avoir créé le mot de passe." -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  ÉTAPE 2 : Entrer vos identifiants" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

# Demander l'email Gmail
$email = Read-Host "Entrez votre email Gmail (ex: votremail@gmail.com)"
if ([string]::IsNullOrWhiteSpace($email)) {
    Write-Host "❌ Email vide, annulation." -ForegroundColor Red
    exit 1
}

# Vérifier le format de l'email
if ($email -notmatch '^[a-zA-Z0-9._%+-]+@gmail\.com$') {
    Write-Host "⚠️  Attention : L'email ne semble pas être un Gmail valide" -ForegroundColor Yellow
    $continue = Read-Host "Continuer quand même ? (O/N)"
    if ($continue -ne "O" -and $continue -ne "o") {
        exit 1
    }
}

# Demander le mot de passe d'application
Write-Host ""
Write-Host "Entrez votre mot de passe d'application Gmail (16 caractères) :" -ForegroundColor Cyan
Write-Host "(Les espaces seront automatiquement supprimés)" -ForegroundColor Gray
$password = Read-Host "Mot de passe" -AsSecureString
$passwordPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto(
    [Runtime.InteropServices.Marshal]::SecureStringToBSTR($password)
)

if ([string]::IsNullOrWhiteSpace($passwordPlain)) {
    Write-Host "❌ Mot de passe vide, annulation." -ForegroundColor Red
    exit 1
}

# Supprimer les espaces du mot de passe
$passwordPlain = $passwordPlain -replace '\s', ''

# Vérifier la longueur
if ($passwordPlain.Length -lt 16) {
    Write-Host "⚠️  Attention : Le mot de passe semble trop court (attendu : 16 caractères)" -ForegroundColor Yellow
    $continue = Read-Host "Continuer quand même ? (O/N)"
    if ($continue -ne "O" -and $continue -ne "o") {
        exit 1
    }
}

Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  ÉTAPE 3 : Configuration automatique" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""

# Définir les variables d'environnement pour la session actuelle
$env:MAIL_USERNAME = $email
$env:MAIL_PASSWORD = $passwordPlain

Write-Host "✅ Variables d'environnement configurées pour cette session" -ForegroundColor Green
Write-Host "   MAIL_USERNAME = $email" -ForegroundColor Gray
Write-Host "   MAIL_PASSWORD = ******" -ForegroundColor Gray
Write-Host ""

# Créer un fichier application-local.yml (dans .gitignore)
$localConfigPath = "backend\notification-service\src\main\resources\application-local.yml"
$configDir = Split-Path -Parent $localConfigPath

if (-not (Test-Path $configDir)) {
    New-Item -ItemType Directory -Path $configDir -Force | Out-Null
}

$localConfigContent = @"
# Configuration locale Gmail (NE PAS COMMITER DANS GIT)
# Ce fichier est automatiquement généré par CONFIGURER-GMAIL-AUTO.ps1
spring:
  mail:
    username: $email
    password: $passwordPlain
"@

try {
    Set-Content -Path $localConfigPath -Value $localConfigContent -Encoding UTF8
    Write-Host "✅ Fichier de configuration locale créé :" -ForegroundColor Green
    Write-Host "   $localConfigPath" -ForegroundColor Gray
    Write-Host ""
} catch {
    Write-Host "⚠️  Impossible de créer le fichier de configuration locale" -ForegroundColor Yellow
    Write-Host "   Les variables d'environnement sont quand même configurées" -ForegroundColor Gray
}

# Option pour rendre permanent
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  ÉTAPE 4 : Rendre la configuration permanente ?" -ForegroundColor Yellow
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""
Write-Host "Les variables sont actuellement valides uniquement pour cette session PowerShell." -ForegroundColor Gray
Write-Host "Si vous les rendez permanentes, elles seront disponibles dans tous les terminaux." -ForegroundColor Gray
Write-Host ""
$makePermanent = Read-Host "Voulez-vous rendre ces variables permanentes ? (O/N)"

if ($makePermanent -eq "O" -or $makePermanent -eq "o") {
    try {
        [System.Environment]::SetEnvironmentVariable("MAIL_USERNAME", $email, [System.EnvironmentVariableTarget]::User)
        [System.Environment]::SetEnvironmentVariable("MAIL_PASSWORD", $passwordPlain, [System.EnvironmentVariableTarget]::User)
        Write-Host ""
        Write-Host "✅ Variables d'environnement définies de manière permanente" -ForegroundColor Green
        Write-Host "   Redémarrez votre terminal pour que les changements prennent effet" -ForegroundColor Yellow
    } catch {
        Write-Host ""
        Write-Host "⚠️  Erreur lors de la définition des variables permanentes" -ForegroundColor Yellow
        Write-Host "   Les variables sont quand même configurées pour cette session" -ForegroundColor Gray
    }
} else {
    Write-Host ""
    Write-Host "ℹ️  Variables configurées uniquement pour cette session PowerShell" -ForegroundColor Cyan
}

Write-Host ""
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host "  ✅ CONFIGURATION TERMINÉE !" -ForegroundColor Green
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor Gray
Write-Host ""
Write-Host "🚀 Prochaines étapes :" -ForegroundColor Cyan
Write-Host "   1. Démarrez le notification-service" -ForegroundColor White
Write-Host "   2. Créez une réservation (frontend ou API)" -ForegroundColor White
Write-Host "   3. Vérifiez votre boîte mail ! 📧" -ForegroundColor White
Write-Host ""
Write-Host "💡 Astuce : Utilisez .\VERIFIER-CONFIG-EMAIL.ps1 pour tester la configuration" -ForegroundColor Gray
Write-Host ""

