# 🚀 Configuration et Exécution dans IntelliJ IDEA

## 📥 Importer le projet dans IntelliJ

### 1. Ouvrir IntelliJ IDEA

### 2. Import Project
- **File** → **Open** → Navigue vers `C:\Users\MSI\Downloads\JEE\backend`
- Sélectionne le dossier `backend` (ou le fichier `backend/pom.xml`)
- Clique sur **OK**

### 3. Configuration Maven
IntelliJ va automatiquement :
- Détecter que c'est un projet Maven multi-module
- Télécharger toutes les dépendances
- Indexer le code

⏱️ **Attends quelques minutes** pendant l'indexation.

---

## ⚙️ Configurer les Run Configurations

### Configuration automatique (RECOMMANDÉ)

IntelliJ détecte automatiquement les applications Spring Boot grâce à l'annotation `@SpringBootApplication`.

**Pour chaque service** :
1. Dans le panneau de gauche (Project), va dans :
   - `config-server/src/main/java/com/eventverse/configserver/ConfigServerApplication.java`
   - Clique droit sur `ConfigServerApplication` → **Run 'ConfigServerApplication'**

2. Répète pour chaque application :
   - `EurekaServerApplication.java` (eureka-server)
   - `UserServiceApplication.java` (user-service)
   - `EventServiceApplication.java` (event-service)
   - `BookingServiceApplication.java` (booking-service)
   - `PaymentServiceApplication.java` (payment-service)
   - `NotificationServiceApplication.java` (notification-service)
   - `ApiGatewayApplication.java` (api-gateway)

### Configuration manuelle (si besoin)

**Run** → **Edit Configurations** → **+** → **Spring Boot**

Pour chaque service :
- **Name** : `Config Server` (par exemple)
- **Main class** : `com.eventverse.configserver.ConfigServerApplication`
- **Module** : `config-server`
- **VM options** (optionnel) : `-Xmx512m`
- **Environment variables** : `JAVA_HOME=C:\Program Files\Java\jdk-24`
- Clique **OK**

---

## 🏃 Ordre de démarrage dans IntelliJ

### IMPORTANT : Démarre dans cet ordre précis

1. **Config Server** (attends qu'il affiche `Started ConfigServerApplication`)
2. **Eureka Server** (attends qu'il affiche `Started EurekaServerApplication`)
3. **Tous les autres services** (en parallèle, dans n'importe quel ordre) :
   - User Service
   - Event Service
   - Booking Service
   - Payment Service
   - Notification Service
4. **API Gateway** (en dernier)

### Comment démarrer
- Dans le panneau **Run** (en haut à droite), sélectionne chaque configuration et clique sur ▶️ (Play)
- Ou clique droit sur l'Application.java → **Run**

---

## 🎯 Services Dashboard dans IntelliJ

IntelliJ affiche automatiquement un panneau **Services** (en bas) qui montre :
- Tous les services Spring Boot en cours d'exécution
- Leur état (Running/Stopped)
- Les logs de chaque service
- Possibilité de redémarrer individuellement

Pour l'ouvrir : **View** → **Tool Windows** → **Services**

---

## 🔧 Configuration JDK dans IntelliJ

Si IntelliJ ne trouve pas le JDK :

1. **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. **Project** → **Project SDK** → **Add SDK** → **JDK**
3. Navigue vers `C:\Program Files\Java\jdk-24`
4. **Language level** : 17 (ou supérieur)
5. Clique **OK**

---

## 🗄️ Configuration MySQL dans IntelliJ (optionnel)

### Connecter IntelliJ à MySQL

1. **View** → **Tool Windows** → **Database**
2. **+** → **Data Source** → **MySQL**
3. Configure :
   - **Host** : `localhost`
   - **Port** : `3306`
   - **Database** : `jee`
   - **User** : `root`
   - **Password** : `root`
4. Clique **Test Connection** → **OK**

Tu verras toutes les tables créées par Hibernate dans chaque schéma (`jee_user`, `jee_event`, etc.).

---

## 🎨 Lancer Angular depuis IntelliJ

### Ouvrir le frontend dans IntelliJ

**File** → **Open** → Sélectionne `C:\Users\MSI\Downloads\JEE\frontend`

Ou ouvre-le dans le même projet :
- Clique droit sur la racine du projet → **Add Directory** → `frontend`

### Créer une Run Configuration npm

1. **Run** → **Edit Configurations** → **+** → **npm**
2. **Name** : `Angular Dev Server`
3. **package.json** : `C:\Users\MSI\Downloads\JEE\frontend\package.json`
4. **Command** : `run`
5. **Scripts** : `start`
6. Clique **OK**

### Lancer Angular
- Sélectionne `Angular Dev Server` dans le dropdown → ▶️
- Ou ouvre le terminal intégré et tape :
  ```bash
  cd frontend
  npm start
  ```

---

## 🌐 Accès aux applications

Une fois tout démarré dans IntelliJ :

| Interface | URL | Description |
|-----------|-----|-------------|
| **Interface Web** | http://localhost:8080 | Page HTML avec tests API |
| **Angular UI** | http://localhost:4200 | Application Angular complète (si npm start lancé) |
| **Eureka Dashboard** | http://localhost:8761 | Monitoring des services |
| **API REST** | http://localhost:8080/api/* | Endpoints backend |

---

## 🐛 Débogage dans IntelliJ

### Démarrer en mode Debug

1. Clique sur l'icône 🐞 (Debug) au lieu de ▶️ (Run)
2. Place des breakpoints dans le code (clique dans la marge gauche)
3. Les requêtes HTTP vont s'arrêter aux breakpoints

### Logs en temps réel

- Le panneau **Run** (en bas) affiche les logs de chaque service
- Filtre par niveau : INFO, DEBUG, ERROR
- Recherche dans les logs : Ctrl+F

---

## 📊 Hot Reload

IntelliJ supporte le hot reload Spring Boot :

1. **File** → **Settings** → **Build, Execution, Deployment** → **Compiler**
2. Coche ✅ **Build project automatically**
3. **Advanced Settings** → Coche ✅ **Allow auto-make to start even if developed application is currently running**

Maintenant, quand tu modifies le code Java, IntelliJ recompile automatiquement et le service redémarre.

---

## 🔥 Raccourcis utiles IntelliJ

| Action | Raccourci |
|--------|-----------|
| Run/Debug | Shift+F10 / Shift+F9 |
| Stop | Ctrl+F2 |
| Rerun | Ctrl+F5 |
| View Logs | Alt+4 |
| Services Panel | Alt+8 |
| Terminal | Alt+F12 |

---

## ✅ Vérification complète

Dans le panneau **Services** (Alt+8), tu devrais voir :

```
Spring Boot
  ├─ config-server [8888] ✓
  ├─ eureka-server [8761] ✓
  ├─ user-service [8091] ✓
  ├─ event-service [8092] ✓
  ├─ booking-service [8093] ✓
  ├─ payment-service [8094] ✓
  ├─ notification-service [8095] ✓
  └─ api-gateway [8080] ✓
```

Si tous affichent ✓ (ou sont verts), tout fonctionne !

---

## 🆘 Problèmes courants

### "Cannot resolve symbol 'SpringBootApplication'"
→ Maven n'a pas téléchargé les dépendances
→ Clique droit sur `backend/pom.xml` → **Maven** → **Reload Project**

### "Port 8080 already in use"
→ Un autre processus utilise le port
→ Arrête-le ou change le port dans `api-gateway/application.yml`

### Services ne s'enregistrent pas dans Eureka
→ Attends 30 secondes après le démarrage d'Eureka
→ Vérifie les logs du service

### MySQL connection error
→ Démarre MySQL et crée la base : `CREATE DATABASE jee;`

---

## 🎯 RESUME

1. **Importe** `backend` dans IntelliJ (File → Open → backend/)
2. **Attends** l'indexation Maven
3. **Démarre** les services dans l'ordre (config → eureka → autres → gateway)
4. **Ouvre** http://localhost:8080

C'est tout ! Le projet tournera complètement dans IntelliJ. 🎉








