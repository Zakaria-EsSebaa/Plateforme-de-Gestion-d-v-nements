import { Component, OnInit } from '@angular/core';
import { CartService, CartItem } from '../../services/cart.service';

@Component({
  selector: 'app-cart-widget',
  templateUrl: './cart-widget.component.html',
  styleUrls: ['./cart-widget.component.scss']
})
export class CartWidgetComponent implements OnInit {
  
  cartItems: CartItem[] = [];
  itemCount: number = 0;
  total: number = 0;
  showCart: boolean = false;
  showCheckout: boolean = false;

  constructor(private cartService: CartService) {}

  ngOnInit(): void {
    this.cartService.cart$.subscribe(items => {
      this.cartItems = items;
      this.itemCount = this.cartService.getItemCount();
      this.total = this.cartService.getTotal();
    });
  }

  toggleCart(): void {
    this.showCart = !this.showCart;
  }

  removeItem(eventId: string): void {
    this.cartService.removeFromCart(eventId);
  }

  updateQuantity(eventId: string, quantity: number): void {
    this.cartService.updateQuantity(eventId, quantity);
  }

  proceedToCheckout(): void {
    if (this.cartItems.length === 0) return;
    this.showCart = false;
    this.showCheckout = true;
    console.log('🛒 Ouverture du checkout professionnel');
  }

  closeCheckout(): void {
    this.showCheckout = false;
  }

  clearCart(): void {
    if (confirm('Vider le panier ?')) {
      this.cartService.clearCart();
    }
  }
}

