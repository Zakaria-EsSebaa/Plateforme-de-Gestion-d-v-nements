# 🚀 Guide de Démarrage EventVerse

## Prérequis

✅ **JDK 17+** installé → `C:\Program Files\Java\jdk-24` (déjà configuré)  
✅ **Maven Wrapper** → `mvnw.cmd` (déjà présent à la racine)  
✅ **Node.js 18+** installé → `C:\Program Files\nodejs` (déjà installé)  
⚠️ **MySQL/MariaDB** → Base de données `jee` doit exister

---

## Option 1 : Démarrage automatique (RECOMMANDÉ)

### Backend (tous les micro-services)

Dans PowerShell, depuis `C:\Users\MSI\Downloads\JEE` :

```powershell
.\start-all.ps1
```

Ce script ouvre automatiquement 8 fenêtres PowerShell (une par service) :
- Config Server (8888)
- Eureka Server (8761)
- User Service (8091)
- Event Service (8092)
- Booking Service (8093)
- Payment Service (8094)
- Notification Service (8095)
- API Gateway (8080) ← point d'entrée principal

⏱️ Attends **2-3 minutes** que tous les services démarrent complètement.

### Frontend Angular

Dans une nouvelle PowerShell :

```powershell
cd C:\Users\MSI\Downloads\JEE\frontend
& "C:\Program Files\nodejs\npm.cmd" start
```

**Si Angular pose la question sur les analytics** :
```
? Would you like to share pseudonymous usage data... (y/N)
```
👉 Tape `N` puis Entrée.

Attends le message :
```
** Angular Live Development Server is listening on localhost:4200 **
```

---

## Option 2 : Démarrage manuel (étape par étape)

### 1. Config Server (OBLIGATOIRE en premier)
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\config-server
..\..\mvnw.cmd spring-boot:run
```

### 2. Eureka Server (attends que Config soit démarré)
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\eureka-server
..\..\mvnw.cmd spring-boot:run
```

### 3. Les micro-services (dans n'importe quel ordre)

**User Service**
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\user-service
..\..\mvnw.cmd spring-boot:run
```

**Event Service**
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\event-service
..\..\mvnw.cmd spring-boot:run
```

**Booking Service**
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\booking-service
..\..\mvnw.cmd spring-boot:run
```

**Payment Service**
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\payment-service
..\..\mvnw.cmd spring-boot:run
```

**Notification Service**
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\notification-service
..\..\mvnw.cmd spring-boot:run
```

### 4. API Gateway (EN DERNIER)
```powershell
cd C:\Users\MSI\Downloads\JEE\backend\api-gateway
..\..\mvnw.cmd spring-boot:run
```

### 5. Frontend Angular
```powershell
cd C:\Users\MSI\Downloads\JEE\frontend
& "C:\Program Files\nodejs\npm.cmd" start
```
(Réponds `N` à la question analytics)

---

## 🌐 Accéder à l'application

Une fois tout démarré :

### Interface complète Angular
👉 **http://localhost:4200**
- Dashboard Client : catalogue événements, réservations
- Dashboard Organisateur : gestion événements
- Dashboard Admin : supervision plateforme

### API REST directes
👉 **http://localhost:8080**
- Interface HTML simple pour tester les API
- Endpoints disponibles : `/api/events`, `/api/auth/register`, `/api/auth/login`

### Monitoring
👉 **http://localhost:8761**
- Eureka Dashboard : état de tous les micro-services

---

## 🧪 Tester les API

### 1. Créer un compte
```powershell
curl -X POST http://localhost:8080/api/auth/register `
  -H "Content-Type: application/json" `
  -d '{\"fullName\":\"Test User\",\"email\":\"test@example.com\",\"password\":\"test123\"}'
```

### 2. Se connecter
```powershell
curl -X POST http://localhost:8080/api/auth/login `
  -H "Content-Type: application/json" `
  -d '{\"email\":\"test@example.com\",\"password\":\"test123\"}'
```
→ Copie le token JWT retourné

### 3. Lister les événements (public)
```powershell
curl http://localhost:8080/api/events
```

---

## ⚠️ Configuration MySQL

**Avant le premier démarrage**, assure-toi que MySQL tourne et que la base `jee` existe :

```sql
CREATE DATABASE IF NOT EXISTS jee CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Les schémas `jee_user`, `jee_event`, `jee_booking`, `jee_payment`, `jee_notification` seront créés automatiquement par Hibernate au démarrage de chaque service.

Si tu veux changer le user/password MySQL (actuellement `root/root`), modifie chaque fichier `backend/*/src/main/resources/application.yml`.

---

## 🛑 Arrêter l'application

**Pour arrêter proprement** :
1. Dans la fenêtre du frontend Angular : `Ctrl+C`
2. Dans chaque fenêtre de micro-service : `Ctrl+C`
3. Ordre recommandé : services métier → gateway → eureka → config

Ou ferme simplement toutes les fenêtres PowerShell.

---

## 🐛 Dépannage

### MySQL non configuré
```
com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure
```
→ Démarre MySQL et crée la base `jee`

### Port déjà utilisé
```
Web server failed to start. Port 8080 was already in use.
```
→ Un autre processus occupe le port. Trouve-le avec `netstat -ano | findstr :8080` et arrête-le.

### npm non reconnu
```
npm : Le terme 'npm' n'est pas reconnu...
```
→ Utilise le chemin complet : `& "C:\Program Files\nodejs\npm.cmd" [commande]`

---

## 📚 Architecture

```
Angular (4200) ──proxy──> API Gateway (8080)
                            │
                            ├──> User Service (8091)
                            ├──> Event Service (8092)
                            ├──> Booking Service (8093)
                            ├──> Payment Service (8094)
                            └──> Notification Service (8095)
                            
                  Tous enregistrés dans Eureka (8761)
                  Configuration centralisée (8888)
```

Bon développement ! 🎉








