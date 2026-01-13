package com.example.dashboard.service;

import com.example.dashboard.domain.claims.Claim;
import com.example.dashboard.domain.claims.Claim.ClaimStatus;
import com.example.dashboard.util.PageRequest;
import com.example.dashboard.util.PageResponse;
import com.example.dashboard.util.Paging;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClaimsService {

    private final List<Claim> claims = List.of(
            new Claim("CLM-2001", "POL-1001", "CUST-100", LocalDate.now().minusDays(7), 15000, ClaimStatus.IN_REVIEW),
            new Claim("CLM-2002", "POL-1002", "CUST-101", LocalDate.now().minusDays(30), 42000, ClaimStatus.APPROVED),
            new Claim("CLM-2003", "POL-1003", "CUST-102", LocalDate.now().minusDays(2), 5000, ClaimStatus.OPEN)
    );

    public List<Claim> findAll(String status) {
        return filterByStatus(claims, status);
    }

    public PageResponse<Claim> findPage(String status, PageRequest pageRequest) {
        List<Claim> filtered = filterByStatus(claims, status);
        Comparator<Claim> comparator = Comparator.comparing(Claim::getCreatedAt);
        return Paging.from(filtered, pageRequest, comparator);
    }

    public Optional<Claim> findById(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return claims.stream()
                .filter(c -> id.equalsIgnoreCase(c.getId()))
                .findFirst();
    }

    private List<Claim> filterByStatus(List<Claim> source, String status) {
        if (status == null || status.isBlank()) {
            return source;
        }
        ClaimStatus target;
        try {
            target = ClaimStatus.valueOf(status.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            return source;
        }
        ClaimStatus finalTarget = target;
        return source.stream()
                .filter(c -> c.getStatus() == finalTarget)
                .collect(Collectors.toList());
    }
}
