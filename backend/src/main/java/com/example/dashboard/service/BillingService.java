package com.example.dashboard.service;

import com.example.dashboard.domain.billing.BillingInvoice;
import com.example.dashboard.domain.billing.BillingInvoice.BillingStatus;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import com.example.dashboard.util.Paging;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class BillingService {

    private final List<BillingInvoice> invoices = List.of(
            new BillingInvoice("INV-1001", "CUST-100", LocalDate.now().minusDays(20), LocalDate.now().minusDays(5), 42000, "EUR", BillingStatus.PAID),
            new BillingInvoice("INV-1002", "CUST-101", LocalDate.now().minusDays(10), LocalDate.now().plusDays(10), 18000, "EUR", BillingStatus.OPEN),
            new BillingInvoice("INV-1003", "CUST-102", LocalDate.now().minusDays(35), LocalDate.now().minusDays(5), 9600, "EUR", BillingStatus.OVERDUE),
            new BillingInvoice("INV-1004", "CUST-103", LocalDate.now().minusDays(5), LocalDate.now().plusDays(25), 21500, "EUR", BillingStatus.OPEN)
    );

    public List<BillingInvoice> findAll(String status) {
        return filterByStatus(invoices, status);
    }

    public PageResponse<BillingInvoice> findPage(String status, PageRequest pageRequest) {
        List<BillingInvoice> filtered = filterByStatus(invoices, status);
        Comparator<BillingInvoice> comparator = resolveComparator(pageRequest.getSortBy());
        return Paging.from(filtered, pageRequest, comparator);
    }

    private List<BillingInvoice> filterByStatus(List<BillingInvoice> source, String status) {
        if (status == null || status.isBlank()) {
            return source;
        }
        BillingStatus target;
        try {
            target = BillingStatus.valueOf(status.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            return source;
        }
        BillingStatus finalTarget = target;
        return source.stream()
                .filter(i -> i.getStatus() == finalTarget)
                .collect(Collectors.toList());
    }

    private Comparator<BillingInvoice> resolveComparator(String sortBy) {
        if ("amount".equalsIgnoreCase(sortBy)) {
            return Comparator.comparingDouble(BillingInvoice::getAmount);
        }
        if ("dueDate".equalsIgnoreCase(sortBy)) {
            return Comparator.comparing(BillingInvoice::getDueDate);
        }
        return Comparator.comparing(BillingInvoice::getId);
    }
}
