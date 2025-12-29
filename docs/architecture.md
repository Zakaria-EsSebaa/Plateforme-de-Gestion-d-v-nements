# Architecture EventVerse

## Vue d’ensemble

```
Angular SPA -> API Gateway (Spring Cloud Gateway)
               |
               +--> User Service (Spring Boot + JPA)
               +--> Event Service (Spring Boot + JPA)
               +--> Booking Service (Spring Boot + JPA + Feign)
               +--> Payment Service (Spring Boot + JPA)
               +--> Notification Service (Spring Boot + JPA)

All services -> Eureka Server (discovery)
               -> Config Server (native profile -> config-repo/)
```

- **Sécurité** : Spring Security + JWT partagé (`shared-security`). Le `user-service` émet les tokens, le gateway et les micro-services les valident.  
- **Résilience** : Gateway applique Resilience4j (`CircuitBreaker` sur chaque route). Possibilité d’ajouter des retry / bulkhead côté Feign.  
- **Persistance** : tous les micro-services partagent la même base MySQL `jee` (tables distinctes par domaine) gérée via Spring Data JPA/Hibernate.  
- **Communication** : REST synchrone (Feign pour booking → event/paiement). Les notifications peuvent évoluer vers des événements asynchrones (Kafka/JMS).  
- **Observabilité** : Spring Boot Actuator exposé (/actuator/health). Ajouter Prometheus/Grafana ou ELK est direct.

## Flux fonctionnels

1. **Authentification**  
   - `POST /api/auth/login` → Spring Security + PasswordEncoder (BCrypt).  
   - Le JWT contient `sub`, `userId`, `roles`.  
2. **CRUD Événements**  
   - `ROLE_ORGANIZER` crée/modifie via `/api/organizer/events`.  
   - `ROLE_ADMIN` peut valider/corriger via `/api/admin/events`.  
   - Catalogue public accessible sans token.  
3. **Réservation**  
   - `booking-service` vérifie la limite de 4 tickets par utilisateur/événement.  
   - Réservation → Feign (`EventClient.reserve`) pour décrémenter l’inventaire.  
4. **Paiement**  
   - `booking-service` appelle `payment-service`. Simulateur retourne SUCCEEDED/FAILED (90% de réussite).  
   - En cas d’échec → libération automatique des sièges.  
5. **Notification** (bonus)  
   - REST `/api/notifications` pour enregistrer et tracer les notifications (mail/SMS).  
   - Prochaine étape : invoquer ce service automatiquement après paiement (webhook ou message).

## Déploiement

- **Local** : l’ordre recommandé est Config Server → Eureka → (services métier) → API Gateway → Angular SPA.  
- **Conteneurisation** : créer un `docker-compose.yml` avec un réseau commun, un volume MySQL et des services Spring Boot.  
- **CI/CD** : lint Angular + tests, build Maven multi-module, scan de sécurité (OWASP Dependency Check), packaging Docker.

Cette documentation complète le rapport demandé (3‑4 pages) : réutilisez les sections ci-dessus en y ajoutant vos choix techniques, difficultés et pistes d’amélioration.

