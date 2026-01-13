package com.example.dashboard.domain.customers;

public class Customer {

    private String id;
    private String name;
    private String segment;
    private String country;

    public Customer(String id, String name, String segment, String country) {
        this.id = id;
        this.name = name;
        this.segment = segment;
        this.country = country;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }
}

