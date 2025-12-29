import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, catchError, of } from 'rxjs';
import { environment } from '../../environments/environment';
import { EventSummary } from '../models/event-summary';
import { Booking } from '../models/booking';
import { OrganizerEvent, EventStatus } from '../models/organizer-event';

@Injectable({ providedIn: 'root' })
export class ApiService {

  private readonly baseUrl = environment.apiBase;
  private readonly eventBase = environment.eventApi;

  constructor(private http: HttpClient) { }

  listEvents(): Observable<EventSummary[]> {
    // FORCE appel direct au service event-service (port 8092) au lieu de l'API Gateway
    return this.http.get<EventSummary[]>(`${this.eventBase}/events`);
  }

  myBookings(): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.baseUrl}/bookings`).pipe(
      catchError(() => of([]))
    );
  }

  listOrganizerEvents(): Observable<OrganizerEvent[]> {
    return this.http.get<OrganizerEvent[]>(`${this.eventBase}/organizer/events`);
  }

  createOrganizerEvent(payload: EventPayload): Observable<OrganizerEvent> {
    // Convertir la date string en format ISO DateTime pour le backend
    const backendPayload = {
      ...payload,
      eventDate: this.formatDateForBackend(payload.eventDate)
    };
    return this.http.post<OrganizerEvent>(`${this.eventBase}/organizer/events`, backendPayload);
  }

  updateOrganizerEvent(eventId: string, payload: EventPayload): Observable<OrganizerEvent> {
    // Convertir la date string en format ISO DateTime pour le backend
    const backendPayload = {
      ...payload,
      eventDate: this.formatDateForBackend(payload.eventDate)
    };
    return this.http.put<OrganizerEvent>(`${this.eventBase}/organizer/events/${eventId}`, backendPayload);
  }

  private formatDateForBackend(dateString: string): string {
    // Convertir "2025-12-10" en "2025-12-10T12:00:00"
    return `${dateString}T12:00:00`;
  }

  deleteOrganizerEvent(eventId: string): Observable<void> {
    return this.http.delete<void>(`${this.eventBase}/organizer/events/${eventId}`);
  }

  bookingsForEvent(eventId: string): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.baseUrl}/organizer/bookings`, { params: { eventId } }).pipe(
      catchError(() => of([]))
    );
  }

  adminEvents(): Observable<OrganizerEvent[]> {
    return this.http.get<OrganizerEvent[]>(`${this.eventBase}/admin/events`);
  }

  updateEventStatus(eventId: string, status: EventStatus): Observable<OrganizerEvent> {
    return this.http.put<OrganizerEvent>(`${this.eventBase}/admin/events/${eventId}/status`, { status });
  }

  // === BOOKING & PAYMENT (Client) ===
  
  createBooking(eventId: string, quantity: number): Observable<Booking> {
    // L'interceptor JWT ajoute automatiquement le token
    return this.http.post<Booking>(`${this.baseUrl}/bookings`, { eventId, quantity });
  }

  payBooking(bookingId: string, paymentMethod: string, email: string): Observable<Booking> {
    // L'interceptor JWT ajoute automatiquement le token
    return this.http.post<Booking>(`${this.baseUrl}/bookings/${bookingId}/pay`, { paymentMethod, email });
  }

  // FORCER la création (sans authentification) - pour développement
  // Appel DIRECT au booking-service (port 8093) pour contourner l'API Gateway
  forceCreateBookingAndPayment(eventId: string, quantity: number, email: string, paymentMethod: string): Observable<any> {
    // Appel DIRECT au booking-service (port 8093) pour FORCER
    const directUrl = 'http://localhost:8093/api/bookings/force';
    console.log('🚀 FORCE: Appel DIRECT à', directUrl);
    return this.http.post<any>(directUrl, {
      eventId,
      quantity,
      email,
      paymentMethod
    }, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
  }

  cancelBooking(bookingId: string): Observable<Booking> {
    return this.http.delete<Booking>(`${this.baseUrl}/bookings/${bookingId}`);
  }

  private mockEvents(): EventSummary[] {
    return [
      {
        id: '1',
        title: 'Concert Afro Groove',
        description: 'Soirée immersive avec mapping vidéo et scénographie 3D.',
        category: 'Concert',
        location: 'Casablanca Arena',
        eventDate: new Date().toISOString(),
        price: 400,
        status: 'PUBLISHED'
      },
      {
        id: '2',
        title: 'Derby de Casablanca',
        description: 'Match à guichets fermés avec tribunes interactives.',
        category: 'Sport',
        location: 'Stade Mohammed V',
        eventDate: new Date(Date.now() + 86400000).toISOString(),
        price: 250,
        status: 'PUBLISHED'
      }
    ];
  }
}

export interface EventPayload {
  title: string;
  description: string;
  category: string;
  location: string;
  eventDate: string;
  capacity: number;
  price: number;
}

