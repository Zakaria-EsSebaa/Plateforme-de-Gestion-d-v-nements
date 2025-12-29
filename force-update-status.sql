-- Script pour forcer la mise à jour du statut des événements
USE jee;

-- Voir tous les événements et leurs statuts actuels
SELECT id, title, status, organizer_id FROM jee_event.events;

-- FORCER LE CHANGEMENT DE STATUT :

-- Pour VALIDER un événement (mettre en APPROVED) :
UPDATE jee_event.events 
SET status = 'APPROVED', updated_at = NOW()
WHERE title = 'Matche de foot';

-- Pour REJETER un événement (mettre en REJECTED) :
-- UPDATE jee_event.events 
-- SET status = 'REJECTED', updated_at = NOW()
-- WHERE title = 'Matche de foot';

-- Pour remettre en PENDING :
-- UPDATE jee_event.events 
-- SET status = 'PENDING', updated_at = NOW()
-- WHERE title = 'Matche de foot';

-- Vérifier le changement
SELECT id, title, status, updated_at FROM jee_event.events WHERE title = 'Matche de foot';

-- BONUS : Valider TOUS les événements en attente
-- UPDATE jee_event.events SET status = 'APPROVED', updated_at = NOW() WHERE status = 'PENDING';

-- Voir le résultat final
SELECT status, COUNT(*) as nombre FROM jee_event.events GROUP BY status;




