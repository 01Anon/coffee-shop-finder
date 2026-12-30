package com.cafefinder.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cafefinder.backend.entity.Cafe;
import com.cafefinder.backend.repository.CafeRepository;

@RestController
@RequestMapping("/api/cafes")
@CrossOrigin(origins = "http://localhost:5173")
public class CafeController {
    private final CafeRepository cafeRepository;

    public CafeController(CafeRepository cafeRepository) {
        this.cafeRepository = cafeRepository;
    }

    @GetMapping
    public List<Cafe> getAllCafes() {
        return cafeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cafe> getCafeById(@PathVariable Long id) {
        return cafeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nearby")
    public List<Cafe> getNearbyCafes(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "5.0") double radiusKm,
            @RequestParam(required = false) Boolean hasWifi,
            @RequestParam(required = false) Cafe.PowerOutlets powerOutlets,
            @RequestParam(required = false) Cafe.NoiseLevel noiseLevel,
            @RequestParam(required = false) Cafe.SeatingCapacity seatingCapacity
    ) {
        return cafeRepository.findNearbyCafesWithFilters(
                lat,
                lng,
                radiusKm,
                hasWifi,
                powerOutlets != null ? powerOutlets.name() : null,
                noiseLevel != null ? noiseLevel.name() : null,
                seatingCapacity != null ? seatingCapacity.name() : null
        );
    }
}