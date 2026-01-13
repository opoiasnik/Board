package com.example.dashboard.service;

import com.example.dashboard.domain.customers.Customer;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import com.example.dashboard.util.Paging;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final List<Customer> customers = List.of(
            new Customer("CUST-100", "Acme Corp", "Enterprise", "AT"),
            new Customer("CUST-101", "Global Logistics", "Enterprise", "DE"),
            new Customer("CUST-102", "Northwind Traders", "MidMarket", "SK"),
            new Customer("CUST-103", "Contoso", "SMB", "CZ")
    );

    public List<Customer> search(String q) {
        if (q == null || q.isBlank()) {
            return customers;
        }
        String query = q.toLowerCase(Locale.ROOT);
        return customers.stream()
                .filter(c -> c.getName().toLowerCase(Locale.ROOT).contains(query)
                        || c.getId().toLowerCase(Locale.ROOT).contains(query))
                .collect(Collectors.toList());
    }

    public PageResponse<Customer> searchPage(String q, PageRequest pageRequest) {
        List<Customer> filtered = search(q);
        Comparator<Customer> comparator = Comparator.comparing(Customer::getName);
        return Paging.from(filtered, pageRequest, comparator);
    }

    public Map<String, Long> groupBySegment() {
        return customers.stream()
                .collect(Collectors.groupingBy(Customer::getSegment, Collectors.counting()));
    }
}
