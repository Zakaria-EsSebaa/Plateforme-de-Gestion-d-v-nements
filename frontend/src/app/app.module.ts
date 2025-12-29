import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { CommonModule } from '@angular/common';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';

import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';
import { ClientDashboardComponent } from './pages/client/client-dashboard.component';
import { OrganizerDashboardComponent } from './pages/organizer/organizer-dashboard.component';
import { AdminDashboardComponent } from './pages/admin/admin-dashboard.component';
import { LoginComponent } from './pages/auth/login.component';
import { EventCardComponent } from './components/event-card/event-card.component';
import { CartWidgetComponent } from './components/cart-widget/cart-widget.component';
import { CheckoutModalComponent } from './components/checkout-modal/checkout-modal.component';
import { JwtInterceptor } from './interceptors/jwt.interceptor';

@NgModule({
  declarations: [
    AppComponent,
    ClientDashboardComponent,
    OrganizerDashboardComponent,
    AdminDashboardComponent,
    LoginComponent,
    EventCardComponent,
    CartWidgetComponent,
    CheckoutModalComponent
  ],
  imports: [
    BrowserModule,
    CommonModule,
    BrowserAnimationsModule,
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,
    RouterModule,
    AppRoutingModule
  ],
  providers: [
    {
      provide: HTTP_INTERCEPTORS,
      useClass: JwtInterceptor,
      multi: true
    }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }

