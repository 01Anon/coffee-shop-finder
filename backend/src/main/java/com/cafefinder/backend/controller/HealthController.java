package com.cafefinder.backend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // Allows React Server to call this API

public class HealthController {
    @GetMapping("/health")
    public Map<String, String> checkHealth() {
        return Map.of(
            "status","UP","message","Coffee Shop Finder Api is Running!"
        );
    }    
}
