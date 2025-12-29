export type EventStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED' | 'PUBLISHED';

export interface OrganizerEvent {
  id: string;
  organizerId?: string;
  title: string;
  description: string;
  category: string;
  location: string;
  eventDate: string;
  capacity: number;
  remainingSeats: number;
  price: number;
  status: EventStatus;
}


