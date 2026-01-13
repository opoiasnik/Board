import { KeycloakService } from './keycloak.service';

export function keycloakInitFactory(keycloak: KeycloakService) {
  return () =>
    keycloak.init({
      url: 'http://localhost:8081/',
      realm: 'enterprise-dashboard',
      clientId: 'dashboard-frontend',
    });
}

