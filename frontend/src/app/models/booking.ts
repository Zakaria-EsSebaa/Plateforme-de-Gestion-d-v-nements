export interface Booking {
  id: string;
  userId: string;
  eventId: string;
  quantity: number;
  totalAmount: number;
  paymentId?: string;
  status: 'PENDING_PAYMENT' | 'CONFIRMED' | 'CANCELLED';
  createdAt: string;
}

export interface BookingRequest {
  eventId: string;
  quantity: number;
}

export interface PaymentTriggerRequest {
  paymentMethod: string;
}
