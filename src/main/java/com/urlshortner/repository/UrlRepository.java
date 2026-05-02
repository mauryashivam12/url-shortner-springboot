package com.urlshortner.repository;

import com.urlshortner.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlMapping, Long> {
 // You need to create two methods
    // Just to heck whether shortCode exist or not
    boolean existsByShortCode(String shortCode);
    // Returning full URL if shortCode exist.
    Optional<UrlMapping> findByShortCode(String shortCode);
}
