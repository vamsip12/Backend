package com.example.hotel_service.repository;

import com.example.hotel_service.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    @Query("""
        SELECT DISTINCT h FROM Hotel h
        JOIN h.amenities a
        WHERE a.name IN :amenities
    """)
    List<Hotel> findByAmenities(@Param("amenities") List<String> amenities);
}
