import { Component, OnInit } from '@angular/core';
import { trigger, transition, style, animate } from '@angular/animations';
import { ApiService, EventPayload } from '../../services/api.service';
import { OrganizerEvent } from '../../models/organizer-event';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-organizer-dashboard',
  templateUrl: './organizer-dashboard.component.html',
  styleUrls: ['./organizer-dashboard.component.scss'],
  animations: [
    trigger('slideIn', [
      transition(':enter', [
        style({ transform: 'translateX(-100%)', opacity: 0 }),
        animate('300ms ease-out', style({ transform: 'translateX(0)', opacity: 1 }))
      ])
    ])
  ]
})
export class OrganizerDashboardComponent implements OnInit {
  events: OrganizerEvent[] = [];
  loading = false;
  success = '';
  error = '';
  
  showForm = false;
  editMode = false;
  currentEventId: string | null = null;
  
  formData: EventPayload = this.getEmptyForm();

  categories = ['Concert', 'Sport', 'Conférence', 'Festival', 'Théâtre', 'Exposition', 'Cinéma'];

  constructor(
    private apiService: ApiService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadMyEvents();
  }

  loadMyEvents(): void {
    this.loading = true;
    this.error = '';

    this.apiService.listOrganizerEvents().subscribe({
      next: (events) => {
        // Obtenir l'ID de l'organisateur connecté depuis le token JWT
        const currentOrganizerId = this.getCurrentUserId();
        
        // Filtrer uniquement les événements de l'organisateur connecté
        // Le backend peut retourner tous les événements si l'organisateur n'en a pas (bug),
        // donc on filtre côté frontend pour n'afficher que ceux de l'organisateur connecté
        this.events = events
          .filter((event): event is OrganizerEvent => {
            // Garder seulement les événements valides avec un ID
            if (!event || !event.id) return false;
            
            // Si on ne peut pas identifier l'utilisateur connecté, ne pas afficher d'événements
            if (!currentOrganizerId) {
              console.warn('Impossible d\'identifier l\'organisateur connecté');
              return false;
            }
            
            // Ne garder que les événements qui appartiennent à l'organisateur connecté
            // Si l'événement n'a pas d'organizerId, on le rejette par sécurité
            return event.organizerId === currentOrganizerId;
          })
          .map((event) => this.normalizeEvent(event))
          .sort((a, b) => {
            // Trier par date (plus récent d'abord)
            const dateA = new Date(a.eventDate || 0).getTime();
            const dateB = new Date(b.eventDate || 0).getTime();
            return dateB - dateA;
          });
        this.loading = false;
        console.log('✓ Événements de l\'organisateur chargés:', this.events.length);
        console.log('✓ Organisateur ID:', currentOrganizerId);
        if (this.events.length > 0) {
          console.log('✓ Événements:', this.events.map(e => ({ id: e.id, title: e.title, location: e.location, organizerId: e.organizerId })));
        }
      },
      error: (err) => {
        this.error = 'Impossible de charger vos événements. Vérifiez que les services sont démarrés.';
        this.loading = false;
        console.error('Erreur chargement:', err);
      }
    });
  }

  openCreateForm(): void {
    this.showForm = true;
    this.editMode = false;
    this.currentEventId = null;
    this.formData = this.getEmptyForm();
    this.error = '';
    this.success = '';
  }

  openEditForm(event: OrganizerEvent): void {
    this.showForm = true;
    this.editMode = true;
    this.currentEventId = event.id;
    this.formData = {
      title: event.title,
      description: event.description,
      category: event.category,
      location: event.location,
      eventDate: event.eventDate.split('T')[0],
      capacity: event.capacity,
      price: event.price
    };
    this.error = '';
    this.success = '';
  }

  closeForm(): void {
    this.showForm = false;
    this.formData = this.getEmptyForm();
  }

  saveEvent(): void {
    if (!this.isFormValid()) {
      this.error = 'Veuillez remplir tous les champs obligatoires.';
      return;
    }

    this.loading = true;
    this.error = '';
    this.success = '';

    const observable = this.editMode && this.currentEventId
      ? this.apiService.updateOrganizerEvent(this.currentEventId, this.formData)
      : this.apiService.createOrganizerEvent(this.formData);

    observable.subscribe({
      next: (savedEvent) => {
        const normalized = this.normalizeEvent(savedEvent);

        if (this.editMode && this.currentEventId) {
          const index = this.events.findIndex(e => e.id === this.currentEventId);
          if (index !== -1) this.events[index] = normalized;
          this.success = '✓ Événement modifié avec succès !';
          // Force le refresh après modification
          setTimeout(() => this.loadMyEvents(), 500);
        } else {
          this.events.unshift(normalized);
          this.success = '✓ Événement créé ! Statut : En cours de validation';
          // Force le refresh après création
          setTimeout(() => this.loadMyEvents(), 500);
        }
        this.loading = false;
        this.closeForm();
        setTimeout(() => this.success = '', 4000);
      },
      error: (err) => {
        this.loading = false;
        this.error = this.getErrorMessage(err);
        console.error('Erreur sauvegarde:', err);
        // Force le refresh même en cas d'erreur
        setTimeout(() => this.loadMyEvents(), 1000);
      }
    });
  }

  deleteEvent(event: OrganizerEvent): void {
    if (!confirm(`Supprimer "${event.title}" définitivement ?`)) return;

    this.loading = true;
    this.error = '';

    this.apiService.deleteOrganizerEvent(event.id).subscribe({
      next: () => {
        this.events = this.events.filter(e => e.id !== event.id);
        this.success = '✓ Événement supprimé';
        this.loading = false;
        setTimeout(() => this.success = '', 3000);
        // Force le refresh de la liste après suppression
        setTimeout(() => this.loadMyEvents(), 500);
      },
      error: (err) => {
        this.error = this.getErrorMessage(err);
        this.loading = false;
        console.error('Erreur suppression:', err);
        // Force le refresh même en cas d'erreur pour synchroniser
        setTimeout(() => this.loadMyEvents(), 1000);
      }
    });
  }

  getStatusLabel(status: string): string {
    const labels: any = {
      'PENDING': 'En cours',
      'APPROVED': 'Validé',
      'REJECTED': 'Rejeté',
      'PUBLISHED': 'Publié',
      'CANCELLED': 'Annulé'
    };
    return labels[status] || status;
  }

  getStatusClass(status: string): string {
    const classes: any = {
      'PENDING': 'status-pending',
      'APPROVED': 'status-approved',
      'REJECTED': 'status-rejected',
      'PUBLISHED': 'status-published',
      'CANCELLED': 'status-cancelled'
    };
    return classes[status] || '';
  }

  private isFormValid(): boolean {
    return !!(
      this.formData.title?.trim() &&
      this.formData.description?.trim() &&
      this.formData.location?.trim() &&
      this.formData.eventDate &&
      this.formData.capacity > 0 &&
      this.formData.price >= 0
    );
  }

  private getEmptyForm(): EventPayload {
    return {
      title: '',
      description: '',
      category: 'Concert',
      location: '',
      eventDate: '',
      capacity: 100,
      price: 0
    };
  }

  private getErrorMessage(err: any): string {
    if (err.status === 0) return 'Service non disponible. Démarrez event-service.';
    if (err.status === 401 || err.status === 403) return 'Non autorisé. Reconnectez-vous.';
    return err.error?.message || 'Une erreur est survenue';
  }

  private normalizeEvent(event: OrganizerEvent): OrganizerEvent {
    // FORCE TOUS les champs pour affichage complet
    const id = event.id || 'temp-' + Date.now() + '-' + Math.random().toString(36).substring(2, 9);
    
    // Force capacity et remainingSeats avec des valeurs numériques valides
    const capacity = (event.capacity !== null && event.capacity !== undefined && !isNaN(event.capacity)) 
      ? Number(event.capacity) 
      : 100;
    const remainingSeats = (event.remainingSeats !== null && event.remainingSeats !== undefined && !isNaN(event.remainingSeats))
      ? Number(event.remainingSeats)
      : capacity;
    const price = (event.price !== null && event.price !== undefined && !isNaN(event.price))
      ? Number(event.price)
      : 0;

    // Force TOUS les champs texte avec des valeurs par défaut
    return {
      ...event,
      id: id,
      title: (event.title && event.title.trim()) || 'Sans titre',
      description: (event.description && event.description.trim()) || 'Aucune description',
      category: (event.category && event.category.trim()) || 'Concert',
      location: (event.location && event.location.trim()) || 'Lieu à définir',
      eventDate: event.eventDate || new Date().toISOString(),
      capacity: capacity,
      remainingSeats: remainingSeats,
      price: price,
      status: event.status || 'PENDING',
      organizerId: event.organizerId || ''
    };
  }

  /**
   * Décode le token JWT et extrait l'ID de l'utilisateur (userId)
   * Le token JWT contient un claim "userId" dans le payload
   */
  private getCurrentUserId(): string | null {
    try {
      const token = this.authService.getToken();
      if (!token) {
        return null;
      }

      // Un JWT est composé de 3 parties séparées par des points : header.payload.signature
      const parts = token.split('.');
      if (parts.length !== 3) {
        return null;
      }

      // Décoder le payload (partie 2) qui est en base64url
      const payload = parts[1];
      // Remplacer les caractères base64url par base64 standard
      const base64 = payload.replace(/-/g, '+').replace(/_/g, '/');
      // Ajouter le padding si nécessaire
      const padded = base64 + '='.repeat((4 - base64.length % 4) % 4);
      
      // Décoder le JSON
      const decodedPayload = JSON.parse(atob(padded));
      
      // Extraire le userId du claim
      return decodedPayload.userId || decodedPayload.sub || null;
    } catch (error) {
      console.error('Erreur lors du décodage du token JWT:', error);
      return null;
    }
  }

}
