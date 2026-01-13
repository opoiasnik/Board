import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

export interface DashboardActivityItem {
  customer: string;
  type: string;
  amount: number;
  status: 'Approved' | 'Pending' | 'Rejected';
}

export interface DashboardSummary {
  totalPremium: number;
  premiumChange: number;
  openClaims: number;
  claimsChange: number;
  activePolicies: number;
  renewalRate: number;
  npsScore: number;
  recent: DashboardActivityItem[];
}

@Injectable({
  providedIn: 'root',
})
export class DashboardService {
  private readonly baseUrl = 'http://localhost:8080/api/dashboard';

  constructor(private http: HttpClient) {}

  getSummary(): Observable<DashboardSummary> {
    return this.http
      .get<DashboardSummary>(`${this.baseUrl}/summary`)
      .pipe(catchError(() => of(this.getFallbackSummary())));
  }

  private getFallbackSummary(): DashboardSummary {
    return {
      totalPremium: 1250000,
      premiumChange: 4.3,
      openClaims: 37,
      claimsChange: -2.1,
      activePolicies: 18420,
      renewalRate: 91,
      npsScore: 54,
      recent: [
        {
          customer: 'Acme Corp',
          type: 'Property Claim',
          amount: 42000,
          status: 'Approved',
        },
        {
          customer: 'Global Logistics',
          type: 'Liability Claim',
          amount: 18000,
          status: 'Pending',
        },
        {
          customer: 'Northwind Traders',
          type: 'Policy Renewal',
          amount: 9600,
          status: 'Approved',
        },
        {
          customer: 'Contoso',
          type: 'Motor Claim',
          amount: 12500,
          status: 'Rejected',
        },
      ],
    };
  }
}

