package com.example.dashboard.api;

import java.util.List;

public class DashboardSummary {

    public static class ActivityItem {
        public String customer;
        public String type;
        public double amount;
        public String status;

        public ActivityItem() {
        }

        public ActivityItem(String customer, String type, double amount, String status) {
            this.customer = customer;
            this.type = type;
            this.amount = amount;
            this.status = status;
        }
    }

    public double totalPremium;
    public double premiumChange;
    public int openClaims;
    public double claimsChange;
    public int activePolicies;
    public int renewalRate;
    public int npsScore;
    public List<ActivityItem> recent;
}

