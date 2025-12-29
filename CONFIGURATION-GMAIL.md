# 📧 Configuration Gmail pour l'envoi d'emails

Ce guide vous explique comment configurer Gmail pour envoyer des emails réels depuis votre application.

---

## ⚠️ IMPORTANT : Mot de passe d'application

**NE METTEZ JAMAIS votre mot de passe Gmail normal dans la configuration !**

Gmail nécessite un **"Mot de passe d'application"** spécial pour les applications tierces.

---

## 📋 Étapes pour créer un mot de passe d'application Gmail

### 1️⃣ Activer la validation en 2 étapes

1. Allez sur [https://myaccount.google.com/security](https://myaccount.google.com/security)
2. Cliquez sur **"Validation en 2 étapes"**
3. Activez-la si ce n'est pas déjà fait
4. Suivez les instructions pour configurer (SMS, application d'authentification, etc.)

> ⚠️ **La validation en 2 étapes est OBLIGATOIRE** pour créer un mot de passe d'application.

---

### 2️⃣ Créer le mot de passe d'application

1. Allez sur [https://myaccount.google.com/apppasswords](https://myaccount.google.com/apppasswords)
   - Ou : Google Account → Sécurité → Validation en 2 étapes → Mots de passe d'application
2. Sélectionnez :
   - **Application** : `Mail`
   - **Appareil** : `Autre (nom personnalisé)` → Tapez "EventVerse"
3. Cliquez sur **"Générer"**
4. **Copiez le mot de passe de 16 caractères** (ex: `abcd efgh ijkl mnop`)
   - ⚠️ **Vous ne pourrez plus le voir après !** Notez-le bien.

---

### 3️⃣ Configurer l'application

Vous avez **2 options** :

#### Option A : Variables d'environnement (RECOMMANDÉ ✅)

**Windows (PowerShell) :**
```powershell
$env:MAIL_USERNAME="votremail@gmail.com"
$env:MAIL_PASSWORD="abcdefghijklmnop"  # Votre mot de passe d'application (sans espaces)
```

**Windows (CMD) :**
```cmd
set MAIL_USERNAME=votremail@gmail.com
set MAIL_PASSWORD=abcdefghijklmnop
```

**Linux/Mac :**
```bash
export MAIL_USERNAME="votremail@gmail.com"
export MAIL_PASSWORD="abcdefghijklmnop"
```

#### Option B : Modifier directement application.yml (moins sécurisé)

Éditez `backend/notification-service/src/main/resources/application.yml` :

```yaml
spring:
  mail:
    username: votremail@gmail.com
    password: abcdefghijklmnop  # Votre mot de passe d'application
```

---

## ✅ Tester l'envoi d'email

1. Démarrez le `notification-service`
2. Créez une réservation via le frontend ou l'endpoint `/api/bookings/force`
3. Vérifiez votre boîte mail (et les spams) !

---

## 🔧 Dépannage

### Erreur : "Username and Password not accepted"

- ✅ Vérifiez que vous utilisez un **mot de passe d'application** (pas votre mot de passe Gmail)
- ✅ Vérifiez que la validation en 2 étapes est activée
- ✅ Vérifiez que le mot de passe d'application est correct (sans espaces)

### Erreur : "Connection timeout"

- ✅ Vérifiez votre connexion Internet
- ✅ Vérifiez que le port 587 n'est pas bloqué par votre firewall

### Email non reçu

- ✅ Vérifiez les **spams/courrier indésirable**
- ✅ Vérifiez les logs du `notification-service` pour voir les erreurs
- ✅ Vérifiez que l'adresse email de destination est correcte

---

## 🔒 Sécurité

- ⚠️ **Ne commitez JAMAIS** votre mot de passe d'application dans Git
- ✅ Utilisez les variables d'environnement
- ✅ Ajoutez `application-local.yml` dans `.gitignore` si vous l'utilisez

---

## 📝 Exemple complet

```yaml
# backend/notification-service/src/main/resources/application-local.yml
# (à créer et ajouter dans .gitignore)
spring:
  mail:
    username: zakariaessebaa@gmail.com
    password: xxxx xxxx xxxx xxxx  # Votre mot de passe d'application
```

---

## 🎯 Résultat attendu

Quand tout est configuré correctement :

1. ✅ Réservation créée
2. ✅ Email envoyé instantanément
3. ✅ Email reçu dans votre boîte mail
4. ✅ Contenu : Détails de la réservation + tickets

---

**Besoin d'aide ?** Vérifiez les logs du `notification-service` pour plus de détails.

