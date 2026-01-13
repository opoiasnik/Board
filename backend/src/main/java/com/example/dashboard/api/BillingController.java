package com.example.dashboard.api;

import com.example.dashboard.domain.billing.BillingInvoice;
import com.example.dashboard.service.BillingService;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping("/invoices")
    @PreAuthorize("hasRole('billing_viewer')")
    public List<BillingInvoice> getInvoices(@RequestParam(value = "status", required = false) String status) {
        return billingService.findAll(status);
    }

    @GetMapping("/invoices/page")
    @PreAuthorize("hasRole('billing_viewer')")
    public PageResponse<BillingInvoice> getInvoicesPage(
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size,
            @RequestParam(value = "sort", defaultValue = "id") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction
    ) {
        PageRequest request = PageRequest.of(page, size, sort, direction);
        return billingService.findPage(status, request);
    }
}
