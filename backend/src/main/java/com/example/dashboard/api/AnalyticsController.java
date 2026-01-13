package com.example.dashboard.api;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @GetMapping("/kpis")
    @PreAuthorize("hasRole('analytics_viewer')")
    public Map<String, Object> kpis() {
        return Map.of(
                "period", "last_30_days",
                "series", List.of(
                        Map.of("metric", "visits", "value", 4823),
                        Map.of("metric", "logins", "value", 3178),
                        Map.of("metric", "quotes", "value", 642),
                        Map.of("metric", "boundPolicies", "value", 214)
                )
        );
    }
}

