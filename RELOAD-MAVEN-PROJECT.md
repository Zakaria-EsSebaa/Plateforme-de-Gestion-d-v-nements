# 🔄 Recharger le Projet Maven dans IntelliJ IDEA

## Problème
Les avertissements "Project configuration is not up-to-date with pom.xml" apparaissent après la mise à jour des versions Spring Boot et Spring Cloud.

## ✅ Solution : Recharger le Projet Maven

### Méthode 1 : Via le Menu Contextuel (RECOMMANDÉ)

1. **Dans l'explorateur de projet** (panneau de gauche)
2. **Clic droit** sur le dossier `backend` (ou sur le fichier `backend/pom.xml`)
3. Sélectionner **`Maven`** → **`Reload Project`**

### Méthode 2 : Via la Fenêtre Maven

1. Ouvrir la fenêtre Maven : **`View`** → **`Tool Windows`** → **`Maven`**
2. Cliquer sur l'icône **↻ (Reload All Maven Projects)** en haut de la fenêtre Maven

### Méthode 3 : Invalider les Caches (si les méthodes précédentes ne fonctionnent pas)

1. **`File`** → **`Invalidate Caches...`**
2. Cocher **"Clear file system cache and Local History"**
3. Cliquer sur **`Invalidate and Restart`**
4. IntelliJ va redémarrer et recharger automatiquement le projet

## ✅ Vérification

Après le rechargement, les avertissements suivants devraient disparaître :
- ✅ "Project configuration is not up-to-date with pom.xml" (pour tous les modules)
- ✅ "The build file has been changed and may need reload to make it effective"

## 📝 Note

Maven a déjà résolu toutes les dépendances avec succès (vérifié via `mvnw dependency:resolve`). 
Le problème est uniquement que l'IDE doit synchroniser sa configuration interne avec les fichiers `pom.xml` mis à jour.



