# 🚀 Guide RAPIDE - Configuration Email Gmail

## ⚡ Configuration en 3 étapes

### Étape 1 : Créer le mot de passe d'application Gmail

1. **Ouvrez ce lien** : https://myaccount.google.com/apppasswords
2. **Sélectionnez** :
   - Application : `Mail`
   - Appareil : `Autre (nom personnalisé)` → Tapez `EventVerse`
3. **Cliquez** sur "Générer"
4. **Copiez** le mot de passe de 16 caractères

> ⚠️ **IMPORTANT** : Utilisez un **mot de passe d'application**, pas votre mot de passe Gmail normal !

---

### Étape 2 : Exécuter le script automatique

Ouvrez PowerShell dans le dossier du projet et exécutez :

```powershell
.\CONFIGURER-GMAIL-AUTO.ps1
```

Le script vous demandera :
- Votre email Gmail
- Votre mot de passe d'application (16 caractères)

**C'est tout !** Le script configure tout automatiquement.

---

### Étape 3 : Vérifier la configuration

```powershell
.\VERIFIER-CONFIG-EMAIL.ps1
```

Ce script vérifie que tout est bien configuré.

---

## ✅ Tester l'envoi d'email

1. **Démarrez le notification-service**
2. **Créez une réservation** (via le frontend ou l'API)
3. **Vérifiez votre boîte mail** 📧

---

## 🔧 Scripts disponibles

| Script | Description |
|--------|-------------|
| `CONFIGURER-GMAIL-AUTO.ps1` | **Configuration automatique complète** (RECOMMANDÉ) |
| `VERIFIER-CONFIG-EMAIL.ps1` | Vérifie que la configuration est correcte |
| `CONFIGURER-GMAIL.ps1` | Configuration manuelle (ancienne version) |

---

## 📝 Que fait le script automatique ?

✅ Configure les variables d'environnement  
✅ Crée un fichier `application-local.yml` (dans .gitignore)  
✅ Propose de rendre la configuration permanente  
✅ Vérifie les formats (email, longueur du mot de passe)  

---

## ❓ Problèmes ?

**Email non reçu ?**
- Vérifiez les **spams**
- Vérifiez les logs du `notification-service`
- Exécutez `.\VERIFIER-CONFIG-EMAIL.ps1`

**Erreur "Username and Password not accepted" ?**
- Utilisez un **mot de passe d'application** (pas votre mot de passe Gmail)
- Vérifiez que la validation en 2 étapes est activée

---

**C'est tout ! Simple et rapide ! 🎉**

