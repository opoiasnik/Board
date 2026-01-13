import { Injectable } from '@angular/core';
import Keycloak, { KeycloakConfig, KeycloakInstance } from 'keycloak-js';

export interface KeycloakProfile {
  username?: string;
  email?: string;
}

@Injectable({
  providedIn: 'root',
})
export class KeycloakService {
  private keycloak?: KeycloakInstance;

  init(config: KeycloakConfig): Promise<boolean> {
    this.keycloak = new (Keycloak as any)(config);

    return this.keycloak
      .init({
        onLoad: 'login-required',
        checkLoginIframe: false,
      })
      .then((authenticated) => authenticated)
      .catch((err) => {
        console.error('Keycloak init failed', err);
        return false;
      });
  }

  get token(): string | undefined {
    return this.keycloak?.token;
  }

  get profile(): KeycloakProfile | undefined {
    const tokenParsed: any = this.keycloak?.tokenParsed;
    if (!tokenParsed) {
      return undefined;
    }
    return {
      username: tokenParsed.preferred_username,
      email: tokenParsed.email,
    };
  }

  async logout(): Promise<void> {
    if (!this.keycloak) {
      return;
    }
    await this.keycloak.logout();
  }
}

