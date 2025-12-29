-- Script de diagnostic EventVerse
-- À exécuter dans MySQL pour vérifier l'état de la base

USE jee;

-- 1. Vérifier les utilisateurs et leurs rôles
SELECT '=== UTILISATEURS ===' as info;
SELECT id, full_name, email, roles, enabled, locked 
FROM jee_user.app_users;

-- 2. Vérifier les événements existants
SELECT '=== EVENEMENTS ===' as info;
SELECT id, title, category, location, organizer_id, status, created_at
FROM jee_event.events
ORDER BY created_at DESC
LIMIT 10;

-- 3. Compter les événements par statut
SELECT '=== STATS PAR STATUT ===' as info;
SELECT status, COUNT(*) as nombre
FROM jee_event.events
GROUP BY status;

-- 4. Compter les événements par organisateur
SELECT '=== EVENEMENTS PAR ORGANISATEUR ===' as info;
SELECT organizer_id, COUNT(*) as nombre_evenements
FROM jee_event.events
GROUP BY organizer_id;

-- 5. Vérifier la structure complète d'un événement (si existe)
SELECT '=== DERNIER EVENEMENT CREE ===' as info;
SELECT *
FROM jee_event.events
ORDER BY created_at DESC
LIMIT 1;




