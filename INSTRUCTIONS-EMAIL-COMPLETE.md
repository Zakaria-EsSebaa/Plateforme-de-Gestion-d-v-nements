# 📧 Instructions Complètes - Configuration Email Gmail

## ✅ Ce qui a été fait automatiquement

✅ Configuration SMTP Gmail ajoutée dans `notification-service`  
✅ Script de configuration automatique créé  
✅ Script de vérification créé  
✅ Fichier `.gitignore` mis à jour (pour ne pas commiter les identifiants)  
✅ Guide rapide créé  

---

## 🚀 CE QUE VOUS DEVEZ FAIRE (3 étapes simples)

### ÉTAPE 1 : Créer le mot de passe d'application Gmail

**Vous devez le faire vous-même** (je ne peux pas accéder à votre compte Google) :

1. **Ouvrez ce lien** dans votre navigateur :
   ```
   https://myaccount.google.com/apppasswords
   ```

2. **Sélectionnez** :
   - **Application** : `Mail`
   - **Appareil** : `Autre (nom personnalisé)` → Tapez `EventVerse`

3. **Cliquez** sur "Générer"

4. **Copiez** le mot de passe de 16 caractères (ex: `abcd efgh ijkl mnop`)
   - ⚠️ **Notez-le bien**, vous ne pourrez plus le voir après !

---

### ÉTAPE 2 : Exécuter le script automatique

1. **Ouvrez PowerShell** dans le dossier du projet :
   ```powershell
   cd C:\Users\MSI\Downloads\JEE
   ```

2. **Exécutez le script** :
   ```powershell
   .\CONFIGURER-GMAIL-AUTO.ps1
   ```

3. **Répondez aux questions** :
   - Entrez votre email Gmail (ex: `zakariaessebaa@gmail.com`)
   - Entrez votre mot de passe d'application (16 caractères, sans espaces)
   - Choisissez si vous voulez rendre la configuration permanente

**C'est tout !** Le script fait tout le reste automatiquement :
- ✅ Configure les variables d'environnement
- ✅ Crée un fichier de configuration locale
- ✅ Vérifie les formats

---

### ÉTAPE 3 : Vérifier et tester

1. **Vérifiez la configuration** :
   ```powershell
   .\VERIFIER-CONFIG-EMAIL.ps1
   ```

2. **Démarrez le notification-service** :
   - Dans IntelliJ : Lancez `NotificationServiceApplication`
   - Ou via ligne de commande : `cd backend\notification-service && mvn spring-boot:run`

3. **Testez l'envoi d'email** :
   - Créez une réservation via le frontend
   - Ou utilisez l'endpoint `/api/bookings/force` avec Postman
   - Vérifiez votre boîte mail ! 📧

---

## 📁 Fichiers créés

| Fichier | Description |
|---------|-------------|
| `CONFIGURER-GMAIL-AUTO.ps1` | **Script principal** - Configuration automatique complète |
| `VERIFIER-CONFIG-EMAIL.ps1` | Vérifie que la configuration est correcte |
| `GUIDE-RAPIDE-EMAIL.md` | Guide rapide en 3 étapes |
| `CONFIGURATION-GMAIL.md` | Guide détaillé complet |
| `DEMARRER-AVEC-EMAIL.bat` | Démarre tous les services avec la config email |

---

## 🎯 Résultat attendu

Quand tout est configuré :

1. ✅ Vous créez une réservation
2. ✅ Le système envoie automatiquement un email
3. ✅ Vous recevez l'email dans votre boîte Gmail avec :
   - Détails de la réservation
   - Informations sur l'événement
   - Tickets individuels (un par billet)

---

## 🔧 Dépannage

### Email non reçu ?

1. **Vérifiez les spams** (courrier indésirable)
2. **Vérifiez les logs** du `notification-service`
3. **Exécutez** `.\VERIFIER-CONFIG-EMAIL.ps1` pour diagnostiquer

### Erreur "Username and Password not accepted" ?

- ✅ Utilisez un **mot de passe d'application** (pas votre mot de passe Gmail)
- ✅ Vérifiez que la validation en 2 étapes est activée
- ✅ Vérifiez que le mot de passe n'a pas d'espaces

### Les variables d'environnement ne sont pas définies ?

- ✅ Exécutez `.\CONFIGURER-GMAIL-AUTO.ps1` à nouveau
- ✅ Ou définissez-les manuellement :
  ```powershell
  $env:MAIL_USERNAME="votremail@gmail.com"
  $env:MAIL_PASSWORD="votre_mot_de_passe_application"
  ```

---

## 📝 Notes importantes

- ⚠️ **NE METTEZ JAMAIS** votre mot de passe Gmail normal dans la configuration
- ✅ Utilisez **toujours** un mot de passe d'application
- ✅ Le fichier `application-local.yml` est dans `.gitignore` (ne sera pas commité)
- ✅ Les variables d'environnement sont plus sécurisées que de mettre les identifiants dans le code

---

## 🎉 C'est tout !

**Résumé ultra-rapide :**
1. Créez le mot de passe d'application Gmail (lien dans ÉTAPE 1)
2. Exécutez `.\CONFIGURER-GMAIL-AUTO.ps1`
3. Testez en créant une réservation

**Besoin d'aide ?** Consultez `GUIDE-RAPIDE-EMAIL.md` pour un guide encore plus simple.

