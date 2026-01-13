package com.example.dashboard.api;

import com.example.dashboard.domain.billing.BillingInvoice;
import com.example.dashboard.domain.claims.Claim;
import com.example.dashboard.service.BillingService;
import com.example.dashboard.service.ClaimsService;
import com.example.dashboard.service.CustomerService;
import com.example.dashboard.service.PortfolioService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final PortfolioService portfolioService;
    private final BillingService billingService;
    private final ClaimsService claimsService;
    private final CustomerService customerService;

    public DashboardController(PortfolioService portfolioService,
                               BillingService billingService,
                               ClaimsService claimsService,
                               CustomerService customerService) {
        this.portfolioService = portfolioService;
        this.billingService = billingService;
        this.claimsService = claimsService;
        this.customerService = customerService;
    }

    @GetMapping("/summary")
    @PreAuthorize("hasRole('dashboard_viewer')")
    public DashboardSummary getSummary() {
        DashboardSummary summary = new DashboardSummary();

        summary.totalPremium = portfolioService.calculateTotalPremium();
        summary.openClaims = (int) portfolioService.countOpenClaims();

        List<BillingInvoice> invoices = billingService.findAll(null);
        List<Claim> claims = claimsService.findAll(null);

        summary.premiumChange = 3.8;
        summary.claimsChange = claims.isEmpty() ? 0 : -1.5;
        summary.activePolicies = 18_420;
        summary.renewalRate = 91;
        summary.npsScore = 54;

        summary.recent = List.of(
                new DashboardSummary.ActivityItem("Acme Corp", "Property Claim", 42_000, "Approved"),
                new DashboardSummary.ActivityItem("Global Logistics", "Liability Claim", 18_000, "Pending"),
                new DashboardSummary.ActivityItem("Northwind Traders", "Policy Renewal", 9_600, "Approved"),
                new DashboardSummary.ActivityItem("Contoso", "Motor Claim", 12_500, "Rejected")
        );

        return summary;
    }
}
