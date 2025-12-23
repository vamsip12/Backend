package com.example.hotel_service.dto;

import java.util.List;

public class HotelResponseDTO {

    private Long id;
    private String name;
    private String location;
    private List<String> amenities;

    public HotelResponseDTO(Long id, String name, String location, List<String> amenities) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.amenities = amenities;
    }

    // getters only (recommended)
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public List<String> getAmenities() { return amenities; }
}
