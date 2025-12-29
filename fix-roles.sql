-- Script pour corriger les rôles dans la base de données
-- À exécuter dans MySQL

USE jee;

-- Afficher les utilisateurs actuels et leurs rôles
SELECT id, full_name, email, roles FROM jee_user.app_users;

-- Mettre à jour les rôles pour ajouter le préfixe ROLE_ si manquant
UPDATE jee_user.app_users 
SET roles = REPLACE(roles, 'CLIENT', 'ROLE_CLIENT')
WHERE roles LIKE '%CLIENT%' AND roles NOT LIKE '%ROLE_CLIENT%';

UPDATE jee_user.app_users 
SET roles = REPLACE(roles, 'ORGANIZER', 'ROLE_ORGANIZER')
WHERE roles LIKE '%ORGANIZER%' AND roles NOT LIKE '%ROLE_ORGANIZER%';

UPDATE jee_user.app_users 
SET roles = REPLACE(roles, 'ADMIN', 'ROLE_ADMIN')
WHERE roles LIKE '%ADMIN%' AND roles NOT LIKE '%ROLE_ADMIN%';

-- Vérifier le résultat
SELECT id, full_name, email, roles FROM jee_user.app_users;




