package com.cafefinder.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cafefinder.backend.entity.Favorite;

@Repository
public interface FavouriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUserId(Long userId);
    Optional<Favorite> findByUserIdAndCafeId(Long userId, Long cafeId);
    boolean existsByUserIdAndCafeId(Long userId, Long cafeId);
}