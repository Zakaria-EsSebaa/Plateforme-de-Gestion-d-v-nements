import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService, LoginRequest, RegisterRequest } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  mode: 'login' | 'register' = 'login';
  loading = false;
  error = '';
  roleHighlights = [
    {
      icon: '👤',
      title: 'Client',
      subtitle: 'Consulter & réserver',
      bullets: [
        'Catalogue d’événements premium',
        'Réservation limitée à 4 tickets',
        'Historique des achats & paiements'
      ]
    },
    {
      icon: '🎪',
      title: 'Organisateur',
      subtitle: 'Créer & superviser',
      bullets: [
        'Publier vos propres événements',
        'Suivre les réservations en temps réel',
        'Mettre à jour les capacités'
      ]
    },
    {
      icon: '⚙️',
      title: 'Admin',
      subtitle: 'Superviser la plateforme',
      bullets: [
        'Valider les événements publiés',
        'Contrôler les utilisateurs & rôles',
        'Monitorer les micro-services'
      ]
    }
  ];

  // Login form
  loginEmail = '';
  loginPassword = '';

  // Register form
  registerFullName = '';
  registerEmail = '';
  registerPassword = '';
  registerRole = 'CLIENT';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  switchMode(newMode: 'login' | 'register'): void {
    this.mode = newMode;
    this.error = '';
  }

  onLogin(): void {
    this.error = '';
    this.loading = true;

    const credentials: LoginRequest = {
      email: this.loginEmail,
      password: this.loginPassword
    };

    this.authService.login(credentials).subscribe({
      next: (response) => {
        this.loading = false;
        this.navigateByRole(response.role);
      },
      error: (err) => {
        this.loading = false;
        this.error = err.error?.message || 'Échec de la connexion. Vérifiez vos identifiants.';
      }
    });
  }

  onRegister(): void {
    this.error = '';
    this.loading = true;

    const data: RegisterRequest = {
      fullName: this.registerFullName,
      email: this.registerEmail,
      password: this.registerPassword,
      role: this.registerRole
    };

    this.authService.register(data).subscribe({
      next: (response) => {
        this.loading = false;
        this.navigateByRole(response.role);
      },
      error: (err) => {
        this.loading = false;
        this.error = err.error?.message || 'Échec de l\'inscription. Réessayez.';
      }
    });
  }

  private navigateByRole(role: string): void {
    switch (role) {
      case 'ADMIN':
        this.router.navigate(['/admin']);
        break;
      case 'ORGANIZER':
        this.router.navigate(['/organizer']);
        break;
      case 'CLIENT':
      default:
        this.router.navigate(['/client']);
        break;
    }
  }
}
