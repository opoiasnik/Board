# Enterprise Dashboard - Nx Monorepo

Enterprise dashboard example on Angular + Java (Spring Boot) + Keycloak, built as an Nx monorepo.

## Projects

- Angular frontend (Nx workspace, multiple apps)
  - `apps/dashboard` – main secured dashboard (Keycloak)
  - `apps/homepage` – marketing/landing page
- Java backend (`backend`) – Spring Boot REST API secured as Keycloak resource server

## Run frontend

```bash
npm install
npm start              # serves homepage
npx nx serve dashboard # serves dashboard app
```

## Run backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on `http://localhost:8080` and exposes `GET /api/dashboard/summary`.

Additional domain APIs:

- `GET /api/billing/invoices?status=OPEN|PAID|OVERDUE` (role `ROLE_billing_viewer`)
- `GET /api/billing/invoices/page?page=&size=&sort=&direction=` (paged, role `ROLE_billing_viewer`)
- `GET /api/claims?status=OPEN|IN_REVIEW|APPROVED|REJECTED` (role `ROLE_claims_viewer`)
- `GET /api/claims/page?page=&size=` (paged, role `ROLE_claims_viewer`)
- `GET /api/claims/{id}` (role `ROLE_claims_viewer`)
- `GET /api/customers?q=term` (role `ROLE_crm_viewer`)
- `GET /api/customers/page?q=&page=&size=` (paged, role `ROLE_crm_viewer`)
- `GET /api/customers/segments` (segment counts, role `ROLE_crm_viewer`)
- `GET /api/reports/performance` (role `ROLE_reports_viewer`)
- `GET /api/analytics/kpis` (role `ROLE_analytics_viewer`)

## Keycloak (expected setup)

- Realm: `enterprise-dashboard`
- Client: `dashboard-frontend` (public) with redirect to Angular dashboard origin
- Roles: `dashboard_viewer`, `billing_viewer`, `claims_viewer`, `crm_viewer`, `reports_viewer`, `analytics_viewer` (mapped to token as roles)

Angular (`apps/dashboard`) uses `keycloak-js` and an `APP_INITIALIZER` to enforce login and send the access token to the Java backend.
