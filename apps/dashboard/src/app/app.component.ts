import { Component } from '@angular/core';
import { KeycloakService } from './keycloak.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss'],
})
export class AppComponent {
  constructor(private keycloak: KeycloakService) {}

  get username(): string {
    return this.keycloak.profile?.username || 'User';
  }

  logout(): void {
    this.keycloak.logout();
  }
}
