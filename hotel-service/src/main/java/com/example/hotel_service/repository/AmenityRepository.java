package com.example.hotel_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_service.entity.Amenity;

public interface AmenityRepository extends JpaRepository<Amenity, Long> {
}
