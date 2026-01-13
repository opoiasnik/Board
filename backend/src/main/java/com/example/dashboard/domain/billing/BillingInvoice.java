package com.example.dashboard.domain.billing;

import java.time.LocalDate;

public class BillingInvoice {

    private String id;
    private String customerId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private double amount;
    private String currency;
    private BillingStatus status;

    public enum BillingStatus {
        OPEN,
        PAID,
        OVERDUE
    }

    public BillingInvoice(String id, String customerId, LocalDate issueDate, LocalDate dueDate, double amount, String currency, BillingStatus status) {
        this.id = id;
        this.customerId = customerId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public BillingStatus getStatus() {
        return status;
    }
}

