package com.example.dashboard.api;

import com.example.dashboard.domain.claims.Claim;
import com.example.dashboard.service.ClaimsService;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimsController {

    private final ClaimsService claimsService;

    public ClaimsController(ClaimsService claimsService) {
        this.claimsService = claimsService;
    }

    @GetMapping
    @PreAuthorize("hasRole('claims_viewer')")
    public List<Claim> getClaims(@RequestParam(value = "status", required = false) String status) {
        return claimsService.findAll(status);
    }

    @GetMapping("/page")
    @PreAuthorize("hasRole('claims_viewer')")
    public PageResponse<Claim> getClaimsPage(
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size
    ) {
        PageRequest request = PageRequest.of(page, size, "createdAt", "desc");
        return claimsService.findPage(status, request);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('claims_viewer')")
    public Claim getClaim(@PathVariable("id") String id) {
        return claimsService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Claim not found: " + id));
    }
}
