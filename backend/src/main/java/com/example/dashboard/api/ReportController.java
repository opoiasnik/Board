package com.example.dashboard.api;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @GetMapping("/performance")
    @PreAuthorize("hasRole('reports_viewer')")
    public Map<String, Object> performance() {
        return Map.of(
                "lossRatio", 0.62,
                "combinedRatio", 0.94,
                "expenseRatio", 0.32,
                "period", "YTD"
        );
    }
}

