package com.example.dashboard.service;

import com.example.dashboard.domain.billing.BillingInvoice;
import com.example.dashboard.domain.claims.Claim;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class PortfolioService {

    private final BillingService billingService;
    private final ClaimsService claimsService;

    public PortfolioService(BillingService billingService, ClaimsService claimsService) {
        this.billingService = billingService;
        this.claimsService = claimsService;
    }

    public double calculateTotalPremium() {
        List<BillingInvoice> invoices = billingService.findAll(null);
        DoubleSummaryStatistics stats = invoices.stream()
                .mapToDouble(BillingInvoice::getAmount)
                .summaryStatistics();
        return stats.getSum();
    }

    public long countOpenClaims() {
        List<Claim> claims = claimsService.findAll("OPEN");
        return claims.size();
    }
}

