package com.cafefinder.backend.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cafes")

public class Cafe {
    
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "has_wifi", nullable = false)
    private Boolean hasWifi = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "power_Outlets", nullable = false)
    private PowerOutlets powerOutlets = PowerOutlets.LIMITED;

    @Enumerated(EnumType.STRING)
    @Column(name = "noise_level", nullable = false)
    private NoiseLevel noiseLevel = NoiseLevel.MODERATE;

    @Enumerated(EnumType.STRING)
    @Column(name = "seating_capacity", nullable = false)
    private SeatingCapacity seatingCapacity = SeatingCapacity.MEDIUM;

    @Column(name = "avg_rating", precision = 3, scale = 2)
    private BigDecimal avgRating = BigDecimal.ZERO;

    public enum PowerOutlets { NONE, LIMITED, PLENTY }
    public enum NoiseLevel {QUIET, MODERATE, LOUD }
    public enum SeatingCapacity { SMALL, MEDIUM, LARGE }

    public Cafe(){}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getname() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public Boolean getHasWifi() { return hasWifi; }
    public void setHasWifi(Boolean hasWifi) { this.hasWifi = hasWifi; }

    public PowerOutlets getPowerOutlets() { return powerOutlets; }
    public void setPowerOutlets(PowerOutlets powerOutlets) { this.powerOutlets = powerOutlets; }

    public NoiseLevel getNoiseLevel() { return noiseLevel; }
    public void setNoiseLevel(NoiseLevel noiseLevel) { this.noiseLevel = noiseLevel; }

    public SeatingCapacity geSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(SeatingCapacity seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    public BigDecimal getAvgRating() { return avgRating;}
    public void setAvgRating(BigDecimal avgRating) { this.avgRating = avgRating; }

}
