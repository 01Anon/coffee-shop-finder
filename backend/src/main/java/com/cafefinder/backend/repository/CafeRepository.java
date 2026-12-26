package com.cafefinder.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cafefinder.backend.entity.Cafe;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Long>{

    @Query(value = """
        SELECT *, (
            6371 * acos(
                LEAST(1.0,GREATEST(-1.0,
                    cos(radians(:lat)) * cos(radians(latitude)) * cos(radians(longitude) - radians(:lng)) + sin(radians(:lat)) * sin(radians(latitude))
                ))   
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
}

