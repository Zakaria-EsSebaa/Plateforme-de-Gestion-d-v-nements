import { Component, OnInit } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { OrganizerEvent, EventStatus } from '../../models/organizer-event';

@Component({
  selector: 'app-admin-dashboard',
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.scss']
})
export class AdminDashboardComponent implements OnInit {
  events: OrganizerEvent[] = [];
  filter: EventStatus | 'ALL' = 'ALL';
  loading = false;
  success = '';
  error = '';
  pendingStatusChange: { [eventId: string]: boolean } = {};

  filters = [
    { label: 'Tous', value: 'ALL' },
    { label: 'En attente', value: 'PENDING' },
    { label: 'Validés', value: 'APPROVED' },
    { label: 'Rejetés', value: 'REJECTED' }
  ];

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.loadEvents();
  }

  get stats() {
    return {
      total: this.events.length,
      pending: this.events.filter(e => e.status === 'PENDING').length,
      approved: this.events.filter(e => e.status === 'APPROVED').length,
      rejected: this.events.filter(e => e.status === 'REJECTED').length
    };
  }

  loadEvents(): void {
    this.loading = true;
    this.error = '';
    this.success = '';

    this.apiService.adminEvents().subscribe({
      next: (data) => {
        this.events = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || 'Erreur lors du chargement des événements';
        this.loading = false;
      }
    });
  }

  filteredEvents(): OrganizerEvent[] {
    if (this.filter === 'ALL') {
      return this.events;
    }
    return this.events.filter(e => e.status === this.filter);
  }

  setFilter(value: EventStatus | 'ALL'): void {
    this.filter = value;
  }

  approve(event: OrganizerEvent): void {
    this.changeStatus(event, 'APPROVED');
  }

  reject(event: OrganizerEvent): void {
    this.changeStatus(event, 'REJECTED');
  }

  resetToPending(event: OrganizerEvent): void {
    this.changeStatus(event, 'PENDING');
  }

  private changeStatus(event: OrganizerEvent, newStatus: EventStatus): void {
    this.pendingStatusChange[event.id] = true;
    this.error = '';
    this.success = '';

    this.apiService.updateEventStatus(event.id, newStatus).subscribe({
      next: (updated) => {
        const index = this.events.findIndex(e => e.id === event.id);
        if (index !== -1) {
          this.events[index] = updated;
        }
        this.success = `Statut mis à jour : ${this.statusLabel(newStatus)}`;
        this.pendingStatusChange[event.id] = false;
      },
      error: (err) => {
        console.error('Erreur mise à jour statut:', err);
        let errorMsg = 'Erreur lors de la mise à jour du statut';
        
        if (err.status === 0) {
          errorMsg = '❌ Service Event non disponible. Vérifiez que event-service (port 8092) est démarré.';
        } else if (err.status === 401 || err.status === 403) {
          errorMsg = '❌ Non autorisé. Reconnectez-vous avec un compte ADMIN.';
        } else if (err.status === 404) {
          errorMsg = '❌ Événement introuvable.';
        } else if (err.status === 500) {
          errorMsg = `❌ Erreur serveur: ${err.error?.message || 'Erreur interne'}`;
        } else if (err.error?.message) {
          errorMsg = `❌ ${err.error.message}`;
        }
        
        this.error = errorMsg;
        this.pendingStatusChange[event.id] = false;
      }
    });
  }

  statusLabel(status: string): string {
    switch (status) {
      case 'PENDING': return 'En attente';
      case 'APPROVED': return 'Validé';
      case 'REJECTED': return 'Rejeté';
      default: return status;
    }
  }

  statusClass(status: string): string {
    switch (status) {
      case 'PENDING': return 'warning';
      case 'APPROVED': return 'success';
      case 'REJECTED': return 'danger';
      default: return '';
    }
  }

  trackEvent(index: number, event: OrganizerEvent): string {
    return event.id;
  }

  getCountByStatus(status: EventStatus): number {
    return this.events.filter(e => e.status === status).length;
  }
}
