# EventVerse – Plateforme de gestion d'événements

Cette solution répond au sujet du **Contrôle JEE** (`file://devoir_G16.pdf`) : une plateforme complète reposant sur une architecture micro-services Spring Boot / Spring Cloud, un front Angular moderne et une base MySQL (`jee`). On y retrouve les rôles **Client**, **Organisateur** et **Admin**, la réservation limitée à 4 tickets, la simulation de paiement, la notification et l’observabilité via Eureka + API Gateway + Config Server + Resilience4j.

## Contenu du dépôt

```
backend/                 # Multi-module Maven (Spring Boot 3.2)
  config-server/         # Spring Cloud Config (profil native -> config-repo/)
  eureka-server/         # Service discovery
  api-gateway/           # Spring Cloud Gateway + circuit breakers
  shared-security/       # Librairie JWT et filtre mutualisé
  user-service/          # Comptes, rôles, auth JWT (Spring Security)
  event-service/         # CRUD événements + capacités
  booking-service/       # Réservation (limite 4) + appels Feign (events/paiements)
  payment-service/       # Simulation de paiement + statuts
  notification-service/  # Envoi & traçage notifications (bonus)
frontend/                # SPA Angular 17 avec dashboards par rôle
config-repo/             # Config centralisée (profil native)
docs/                    # Documentation d’architecture (à compléter si besoin)
```

## Prérequis

- JDK 17+
- Maven 3.9+ (ou `mvnw` si vous l’ajoutez ultérieurement)
- MySQL (ou MariaDB) avec une base unique `jee` (toutes les tables y sont créées automatiquement)
- Node.js 18+ & Angular CLI 17 pour le front

## 🚀 Lancer l'application complète

### Méthode 1 : Script automatique (RECOMMANDÉ)

**Depuis l'explorateur Windows**, double-clique sur `RUN.bat` à la racine du projet.

Cela ouvre automatiquement 8 fenêtres CMD (une par service) dans le bon ordre.

⏱️ **Attends 2-3 minutes** que tous les services démarrent.

### Méthode 2 : Manuelle

**1. Config Server** (démarrer EN PREMIER)
```powershell
cd backend\config-server
..\..\mvnw.cmd spring-boot:run
```

**2. Eureka Server** (attendre que Config soit démarré)
```powershell
cd backend\eureka-server
..\..\mvnw.cmd spring-boot:run
```

**3. Micro-services** (dans n'importe quel ordre, chacun dans sa propre fenêtre)
```powershell
cd backend\user-service;          ..\..\mvnw.cmd spring-boot:run
cd backend\event-service;         ..\..\mvnw.cmd spring-boot:run
cd backend\booking-service;       ..\..\mvnw.cmd spring-boot:run
cd backend\payment-service;       ..\..\mvnw.cmd spring-boot:run
cd backend\notification-service;  ..\..\mvnw.cmd spring-boot:run
```

**4. API Gateway** (EN DERNIER)
```powershell
cd backend\api-gateway
..\..\mvnw.cmd spring-boot:run
```

**5. Frontend Angular** (optionnel, dans une nouvelle fenêtre)
```powershell
cd frontend
& "C:\Program Files\nodejs\npm.cmd" start
```
(Si Angular demande les analytics, tape `N` puis Entrée)

## 🌐 Accéder à l'application

Une fois les services démarrés :

### Interface web principale
👉 **http://localhost:8080** (via API Gateway)
- Interface HTML interactive pour tester les API
- Boutons pour register/login/liste événements
- État de tous les services

### Interface Angular complète (si `npm start` lancé)
👉 **http://localhost:4200**
- Dashboard Client : catalogue événements, réservations
- Dashboard Organisateur : gestion événements
- Dashboard Admin : supervision plateforme

### Monitoring
👉 **http://localhost:8761** (Eureka Dashboard)
- Vue de tous les micro-services enregistrés

## 📡 Endpoints clés

- `POST /api/auth/register` / `POST /api/auth/login` → obtention JWT
- `GET /api/events` (public), `POST /api/organizer/events` (ROLE_ORGANIZER)
- `POST /api/bookings` (ROLE_USER) → max 4 tickets + verrouillage inventaire
- `POST /api/bookings/{id}/pay` → appel payment-service + notification

## Sécurité & résilience

- **Spring Security + JWT** via `shared-security` (génération côté `user-service`, validation dans chaque micro-service et au gateway si nécessaire).
- **Resilience4j** configuré dans l’API Gateway pour protéger les appels inter-services.
- **Spring Cloud Config** + `config-repo/` pour centraliser les propriétés (actuellement minimal, prêt à accueillir vos secrets chiffrés).
- **Eureka + Gateway** pour la découverte dynamique et le routage unique.

## Travaux restants / améliorations

- Ajouter la persistance des tokens de notification et déclencher automatiquement `notification-service` après les paiements (webhook ou événements).  
- Raccorder un provider d’email / SMS réel.  
- Mettre en place Docker Compose + scripts d’initialisation SQL pour automatiser les schémas.  
- Compléter `docs/architecture.md` avec un diagramme UML ou C4 détaillé, ainsi que le rapport demandé (3‑4 pages).

## Références

- Sujet de contrôle : [file://devoir_G16.pdf](file://devoir_G16.pdf)
- Spring Boot 3.2 / Spring Cloud 2023.0.1 / Angular 17 (2025)

Bon développement ! Ajustez les valeurs (`app.security.jwt.secret`, URL MySQL, etc.) dans `config-repo/` ou via des variables d’environnement pour une utilisation en production.

