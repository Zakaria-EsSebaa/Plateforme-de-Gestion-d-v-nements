# EventVerse - Démarrage Frontend Angular
# Execute ce script pour lancer l'interface Angular sur port 4200

$rootDir = "C:\Users\MSI\Downloads\JEE"

Write-Host "🎨 Démarrage du frontend Angular..." -ForegroundColor Cyan
Write-Host ""

cd "$rootDir\frontend"

# Désactiver analytics Angular pour éviter les prompts
& "C:\Program Files\nodejs\npx.cmd" ng analytics disable 2>$null

Write-Host "📦 Installation des dépendances npm..." -ForegroundColor Green
& "C:\Program Files\nodejs\npm.cmd" install

Write-Host ""
Write-Host "▶ Démarrage du serveur de développement Angular..." -ForegroundColor Green
& "C:\Program Files\nodejs\npm.cmd" start

# Note: npm start lance 'ng serve --proxy-config proxy.conf.json'
# L'application sera accessible sur http://localhost:4200
# Les requêtes /api/* seront proxifiées vers http://localhost:8080








