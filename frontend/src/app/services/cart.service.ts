import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';
import { EventSummary } from '../models/event-summary';

export interface CartItem {
  event: EventSummary;
  quantity: number;
}

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private readonly MAX_TICKETS_PER_EVENT = 4;
  private cartItems = new BehaviorSubject<CartItem[]>([]);
  public cart$: Observable<CartItem[]> = this.cartItems.asObservable();

  constructor() {
    // Charger le panier depuis localStorage
    const saved = localStorage.getItem('eventverse_cart');
    if (saved) {
      try {
        this.cartItems.next(JSON.parse(saved));
      } catch (e) {
        console.error('Erreur chargement panier:', e);
      }
    }
  }

  addToCart(event: EventSummary, quantity: number = 1): boolean {
    const items = this.cartItems.value;
    const existingItem = items.find(item => item.event.id === event.id);

    if (existingItem) {
      const newQuantity = existingItem.quantity + quantity;
      if (newQuantity > this.MAX_TICKETS_PER_EVENT) {
        console.warn(`Maximum ${this.MAX_TICKETS_PER_EVENT} billets par événement`);
        return false;
      }
      existingItem.quantity = newQuantity;
    } else {
      if (quantity > this.MAX_TICKETS_PER_EVENT) {
        console.warn(`Maximum ${this.MAX_TICKETS_PER_EVENT} billets par événement`);
        return false;
      }
      items.push({ event, quantity });
    }

    this.saveCart(items);
    console.log('✅ Ajouté au panier:', event.title, 'x', quantity);
    return true;
  }

  removeFromCart(eventId: string): void {
    const items = this.cartItems.value.filter(item => item.event.id !== eventId);
    this.saveCart(items);
  }

  updateQuantity(eventId: string, quantity: number): boolean {
    if (quantity < 1 || quantity > this.MAX_TICKETS_PER_EVENT) {
      return false;
    }

    const items = this.cartItems.value;
    const item = items.find(i => i.event.id === eventId);
    if (item) {
      item.quantity = quantity;
      this.saveCart(items);
      return true;
    }
    return false;
  }

  clearCart(): void {
    this.saveCart([]);
  }

  getTotal(): number {
    return this.cartItems.value.reduce((sum, item) => 
      sum + (item.event.price * item.quantity), 0
    );
  }

  getItemCount(): number {
    return this.cartItems.value.reduce((sum, item) => sum + item.quantity, 0);
  }

  getItems(): CartItem[] {
    return this.cartItems.value;
  }

  private saveCart(items: CartItem[]): void {
    this.cartItems.next(items);
    localStorage.setItem('eventverse_cart', JSON.stringify(items));
  }
}

