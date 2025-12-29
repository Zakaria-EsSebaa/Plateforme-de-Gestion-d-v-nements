import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ClientDashboardComponent } from './pages/client/client-dashboard.component';
import { OrganizerDashboardComponent } from './pages/organizer/organizer-dashboard.component';
import { AdminDashboardComponent } from './pages/admin/admin-dashboard.component';
import { LoginComponent } from './pages/auth/login.component';
import { AuthGuard } from './guards/auth.guard';

const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'client', component: ClientDashboardComponent, canActivate: [AuthGuard], data: { roles: ['CLIENT', 'ROLE_CLIENT', 'ORGANIZER', 'ROLE_ORGANIZER', 'ADMIN', 'ROLE_ADMIN'] } },
  { path: 'organizer', component: OrganizerDashboardComponent, canActivate: [AuthGuard], data: { roles: ['ORGANIZER', 'ROLE_ORGANIZER', 'ADMIN', 'ROLE_ADMIN'] } },
  { path: 'admin', component: AdminDashboardComponent, canActivate: [AuthGuard], data: { roles: ['ADMIN', 'ROLE_ADMIN'] } },
  { path: '', redirectTo: 'client', pathMatch: 'full' },
  { path: '**', redirectTo: 'login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes, { bindToComponentInputs: true })],
  exports: [RouterModule]
})
export class AppRoutingModule { }

