package com.example.dashboard.api;

import com.example.dashboard.domain.customers.Customer;
import com.example.dashboard.service.CustomerService;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    @PreAuthorize("hasRole('crm_viewer')")
    public List<Customer> search(@RequestParam(value = "q", required = false) String query) {
        return customerService.search(query);
    }

    @GetMapping("/page")
    @PreAuthorize("hasRole('crm_viewer')")
    public PageResponse<Customer> searchPage(
            @RequestParam(value = "q", required = false) String query,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size
    ) {
        PageRequest request = PageRequest.of(page, size, "name", "asc");
        return customerService.searchPage(query, request);
    }

    @GetMapping("/segments")
    @PreAuthorize("hasRole('crm_viewer')")
    public Map<String, Long> segments() {
        return customerService.groupBySegment();
    }
}
