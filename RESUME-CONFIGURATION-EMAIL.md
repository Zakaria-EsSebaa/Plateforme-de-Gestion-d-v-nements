# ✅ Configuration Email - Résumé Rapide

## 🎯 Ce qui a été fait

✅ **Configuration SMTP Gmail** ajoutée dans `notification-service`
✅ **Guide complet** créé : `CONFIGURATION-GMAIL.md`
✅ **Script PowerShell** créé : `CONFIGURER-GMAIL.ps1`

---

## 🚀 Pour activer l'envoi d'emails

### Option 1 : Script PowerShell (RECOMMANDÉ)

```powershell
.\CONFIGURER-GMAIL.ps1
```

Le script vous demandera :
- Votre email Gmail
- Votre mot de passe d'application Gmail (16 caractères)

### Option 2 : Variables d'environnement manuelles

```powershell
$env:MAIL_USERNAME="votremail@gmail.com"
$env:MAIL_PASSWORD="votre_mot_de_passe_application"
```

### Option 3 : Modifier application.yml directement

Éditez `backend/notification-service/src/main/resources/application.yml` :

```yaml
spring:
  mail:
    username: votremail@gmail.com
    password: votre_mot_de_passe_application
```

---

## ⚠️ IMPORTANT : Mot de passe d'application

**NE METTEZ JAMAIS votre mot de passe Gmail normal !**

Vous devez créer un **"Mot de passe d'application"** :
1. Allez sur [https://myaccount.google.com/apppasswords](https://myaccount.google.com/apppasswords)
2. Activez la validation en 2 étapes si nécessaire
3. Créez un mot de passe d'application pour "Mail"
4. Utilisez ce mot de passe (16 caractères)

**Voir `CONFIGURATION-GMAIL.md` pour les instructions détaillées.**

---

## ✅ Tester

1. Configurez les variables d'environnement (voir ci-dessus)
2. Démarrez le `notification-service`
3. Créez une réservation via le frontend ou l'endpoint `/api/bookings/force`
4. Vérifiez votre boîte mail ! 📧

---

## 📧 Quand l'email est envoyé

L'email est envoyé automatiquement quand :
- ✅ Une réservation est créée ET payée
- ✅ Via l'endpoint `/api/bookings/force` (création + paiement en une fois)

Le contenu de l'email inclut :
- Détails de la réservation
- Informations sur l'événement
- Tickets individuels (un par billet)

---

## 🔧 Dépannage

**Email non reçu ?**
- ✅ Vérifiez les **spams**
- ✅ Vérifiez les logs du `notification-service`
- ✅ Vérifiez que les variables d'environnement sont bien définies

**Erreur "Username and Password not accepted" ?**
- ✅ Utilisez un **mot de passe d'application** (pas votre mot de passe Gmail)
- ✅ Vérifiez que la validation en 2 étapes est activée

---

**Tout est prêt ! Configurez Gmail et testez ! 🚀**

