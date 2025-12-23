 package com.example.hotel_service.controller;

import com.example.hotel_service.dto.HotelResponseDTO;
import com.example.hotel_service.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@CrossOrigin(origins = "http://localhost:4200")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    // ✅ Map View
    @GetMapping("/map-view")
    public String mapView() {
        return service.getMapView();
    }

    // ✅ Filter Hotels by Amenities (FIXED)
    @GetMapping("/filter")
    public List<HotelResponseDTO> filter(@RequestParam List<String> amenities) {
        return service.filterHotels(amenities);
    }

    // ✅ Tax Breakdown
    @GetMapping("/tax")
    public String tax(@RequestParam double amount) {
        return service.taxBreakdown(amount);
    }
}
