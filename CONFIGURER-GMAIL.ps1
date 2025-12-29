# Script PowerShell pour configurer les variables d'environnement Gmail
# Usage: .\CONFIGURER-GMAIL.ps1

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Configuration Gmail pour EventVerse" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Demander l'email Gmail
$email = Read-Host "Entrez votre email Gmail (ex: votremail@gmail.com)"
if ([string]::IsNullOrWhiteSpace($email)) {
    Write-Host "❌ Email vide, annulation." -ForegroundColor Red
    exit 1
}

# Demander le mot de passe d'application
Write-Host ""
Write-Host "⚠️  IMPORTANT : Utilisez un MOT DE PASSE D'APPLICATION (16 caractères)" -ForegroundColor Yellow
Write-Host "   Pas votre mot de passe Gmail normal !" -ForegroundColor Yellow
Write-Host "   Voir CONFIGURATION-GMAIL.md pour les instructions" -ForegroundColor Yellow
Write-Host ""
$password = Read-Host "Entrez votre mot de passe d'application Gmail" -AsSecureString
$passwordPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto(
    [Runtime.InteropServices.Marshal]::SecureStringToBSTR($password)
)

if ([string]::IsNullOrWhiteSpace($passwordPlain)) {
    Write-Host "❌ Mot de passe vide, annulation." -ForegroundColor Red
    exit 1
}

# Supprimer les espaces du mot de passe (Gmail les affiche parfois avec des espaces)
$passwordPlain = $passwordPlain -replace '\s', ''

# Définir les variables d'environnement pour la session actuelle
$env:MAIL_USERNAME = $email
$env:MAIL_PASSWORD = $passwordPlain

Write-Host ""
Write-Host "✅ Variables d'environnement configurées pour cette session PowerShell" -ForegroundColor Green
Write-Host "   MAIL_USERNAME = $email" -ForegroundColor Gray
Write-Host "   MAIL_PASSWORD = ******" -ForegroundColor Gray
Write-Host ""
Write-Host "📝 Note : Ces variables sont valides uniquement pour cette session PowerShell" -ForegroundColor Yellow
Write-Host "   Pour les rendre permanentes, ajoutez-les dans les variables d'environnement système" -ForegroundColor Yellow
Write-Host ""
Write-Host "🚀 Vous pouvez maintenant démarrer le notification-service" -ForegroundColor Cyan
Write-Host ""

# Option pour rendre permanent
$makePermanent = Read-Host "Voulez-vous rendre ces variables permanentes ? (O/N)"
if ($makePermanent -eq "O" -or $makePermanent -eq "o") {
    [System.Environment]::SetEnvironmentVariable("MAIL_USERNAME", $email, [System.EnvironmentVariableTarget]::User)
    [System.Environment]::SetEnvironmentVariable("MAIL_PASSWORD", $passwordPlain, [System.EnvironmentVariableTarget]::User)
    Write-Host "✅ Variables d'environnement définies de manière permanente" -ForegroundColor Green
    Write-Host "   Redémarrez votre terminal pour que les changements prennent effet" -ForegroundColor Yellow
}

