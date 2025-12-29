# 🎯 SOLUTION FINALE - EventVerse

## LE PROBLÈME
Le service `event-service` (port 8092) doit être relancé avec les modifications mais n'arrive pas à démarrer car le port est occupé.

## LA SOLUTION (2 minutes)

### Étape 1 : Ouvrir PowerShell
1. Appuyer sur `Windows + X`
2. Choisir "Windows PowerShell"

### Étape 2 : Arrêter l'ancien service
Copier-coller cette commande :
```powershell
taskkill /F /FI "WINDOWTITLE eq *Event*"
```

Appuyer sur Entrée.

### Étape 3 : Attendre 5 secondes
```powershell
Start-Sleep -Seconds 5
```

### Étape 4 : Lancer le nouveau service
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\event-service
```

Puis :
```powershell
& ..\..\mvnw.cmd spring-boot:run
```

### Étape 5 : ATTENDRE (important!)
Ne rien faire pendant 40 secondes.

Tu dois voir :
```
Started EventServiceApplication in X.XXX seconds
```

### Étape 6 : Tester
1. Ouvrir http://localhost:4200
2. Se connecter comme ORGANIZER
3. Cliquer "Créer un événement"
4. Remplir le formulaire
5. Cliquer "Créer"

✅ L'événement apparaît avec statut "En cours"
✅ Tu peux le modifier/supprimer
✅ Les animations fonctionnent

## C'EST TOUT

Si tu fais exactement ces étapes SANS ANNULER la commande, ça marche à 100%.

---

## ALTERNATIVE : Double-cliquer sur START-EVENT-SERVICE.bat

Dans l'Explorateur Windows :
`C:\Users\MSI\Downloads\JEE\START-EVENT-SERVICE.bat`

Attendre 40 secondes → Tester.




