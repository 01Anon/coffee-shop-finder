package com.cafefinder.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cafefinder.backend.entity.Cafe;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Long> {

    @Query(value = """
        SELECT *, (
            6371 * acos(
                LEAST(1.0, GREATEST(-1.0,
                    cos(radians(:lat)) * cos(radians(latitude)) *
                    cos(radians(longitude) - radians(:lng)) +
                    sin(radians(:lat)) * sin(radians(latitude))
                ))
            )
        ) AS distance_km
        FROM cafes
        HAVING distance_km <= :radiusKm
        ORDER BY distance_km ASC
        """, nativeQuery = true)
    List<Cafe> findNearbyCafes(
        @Param("lat") double lat,
        @Param("lng") double lng,
        @Param("radiusKm") double radiusKm
    );

    @Query(value = """
        SELECT * FROM (
            SELECT c.*, (
                6371 * acos(
                    LEAST(1.0, GREATEST(-1.0,
                        cos(radians(:lat)) * cos(radians(c.latitude)) *
                        cos(radians(c.longitude) - radians(:lng)) +
                        sin(radians(:lat)) * sin(radians(c.latitude))
                    ))
                )
            ) AS distance_km
            FROM cafes c
            WHERE (:hasWifi IS NULL OR c.has_wifi = :hasWifi)
              AND (:powerOutlets IS NULL OR c.power_outlets = :powerOutlets)
              AND (:noiseLevel IS NULL OR c.noise_level = :noiseLevel)
              AND (:seatingCapacity IS NULL OR c.seating_capacity = :seatingCapacity)
        ) AS filtered
        WHERE distance_km <= :radiusKm
        ORDER BY distance_km ASC
        """, nativeQuery = true)
    List<Cafe> findNearbyCafesWithFilters(
        @Param("lat") double lat,
        @Param("lng") double lng,
        @Param("radiusKm") double radiusKm,
        @Param("hasWifi") Boolean hasWifi,
        @Param("powerOutlets") String powerOutlets,
        @Param("noiseLevel") String noiseLevel,
        @Param("seatingCapacity") String seatingCapacity
    );
}