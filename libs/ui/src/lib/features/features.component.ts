import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-features',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './features.component.html',
  styleUrls: ['./features.component.scss'],
})
export class FeaturesComponent {
  features = [
    {
      icon: '🛡️',
      title: 'Real-time Analytics',
      description: 'Monitor key business metrics in real time',
    },
    {
      icon: '💼',
      title: 'Role-based Access',
      description: 'Secure access control with Keycloak roles',
    },
    {
      icon: '👥',
      title: 'API Integration',
      description: 'Connect multiple backend services and APIs',
    },
    {
      icon: '📱',
      title: 'Custom Dashboards',
      description: 'Build dashboards tailored to your teams',
    },
  ];
}
