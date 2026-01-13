package com.example.dashboard.domain.claims;

import java.time.LocalDate;

public class Claim {

    private String id;
    private String policyNumber;
    private String customerId;
    private LocalDate createdAt;
    private double amount;
    private ClaimStatus status;

    public enum ClaimStatus {
        OPEN,
        IN_REVIEW,
        APPROVED,
        REJECTED
    }

    public Claim(String id, String policyNumber, String customerId, LocalDate createdAt, double amount, ClaimStatus status) {
        this.id = id;
        this.policyNumber = policyNumber;
        this.customerId = customerId;
        this.createdAt = createdAt;
        this.amount = amount;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public ClaimStatus getStatus() {
        return status;
    }
}

