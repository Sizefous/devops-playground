package com.devops.playground.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public HealthStatus health() {
        return new HealthStatus("UP");
    }

    record HealthStatus(String status) {}
}
