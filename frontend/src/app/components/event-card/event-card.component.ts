import { Component, Input } from '@angular/core';
import { EventSummary } from '../../models/event-summary';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-event-card',
  templateUrl: './event-card.component.html',
  styleUrls: ['./event-card.component.scss']
})
export class EventCardComponent {
  @Input() event!: EventSummary;
  
  quantity: number = 1;
  showSuccess: boolean = false;

  constructor(private cartService: CartService) {}

  get statusLabel(): string {
    if (!this.event?.status) {
      return '';
    }
    switch (this.event.status) {
      case 'APPROVED':
        return 'Validé';
      case 'PUBLISHED':
        return 'Publié';
      default:
        return this.event.status;
    }
  }

  addToCart(): void {
    const success = this.cartService.addToCart(this.event, this.quantity);
    if (success) {
      this.showSuccess = true;
      setTimeout(() => this.showSuccess = false, 2000);
      this.quantity = 1; // Reset
    }
  }

  incrementQuantity(): void {
    if (this.quantity < 4) this.quantity++;
  }

  decrementQuantity(): void {
    if (this.quantity > 1) this.quantity--;
  }
}

