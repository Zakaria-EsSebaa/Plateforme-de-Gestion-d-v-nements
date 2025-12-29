import { Component, OnInit } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { EventSummary } from '../../models/event-summary';
import { Booking } from '../../models/booking';

@Component({
  selector: 'app-client-dashboard',
  templateUrl: './client-dashboard.component.html',
  styleUrls: ['./client-dashboard.component.scss']
})
export class ClientDashboardComponent implements OnInit {

  events: EventSummary[] = [];
  bookings: Booking[] = [];
  loading: boolean = true;
  error: string = '';

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    console.log('🔵 CLIENT: Chargement des événements validés...');
    this.loadValidatedEvents();
    this.api.myBookings().subscribe(bookings => this.bookings = bookings);
  }

  loadValidatedEvents(): void {
    this.loading = true;
    this.error = '';
    
    this.api.listEvents().subscribe({
      next: (events) => {
        console.log('✅ CLIENT: Événements reçus du backend:', events);
        
        // Le backend filtre déjà par APPROVED/PUBLISHED
        // On garde tous les événements reçus
        this.events = events
          .filter(event => event && event.id) // Seulement ceux avec ID
          .sort((a, b) => {
            const dateA = a.eventDate ? new Date(a.eventDate).getTime() : 0;
            const dateB = b.eventDate ? new Date(b.eventDate).getTime() : 0;
            return dateA - dateB;
          });
        
        console.log('✅ CLIENT: Événements affichés:', this.events.length);
        this.events.forEach(e => console.log(`  - ${e.title} (${e.status})`));
        this.loading = false;
      },
      error: (err) => {
        console.error('❌ CLIENT: Erreur chargement événements:', err);
        this.error = 'Impossible de charger les événements. Vérifiez que les services sont démarrés.';
        this.loading = false;
      }
    });
  }
}

