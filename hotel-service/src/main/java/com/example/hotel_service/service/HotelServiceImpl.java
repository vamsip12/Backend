package com.example.hotel_service.service;

import com.example.hotel_service.dto.HotelResponseDTO;
import com.example.hotel_service.entity.Hotel;
import com.example.hotel_service.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // ✅ FILTER HOTELS BY AMENITIES
    @Override
    public List<HotelResponseDTO> filterHotels(List<String> amenities) {

        List<Hotel> hotels = hotelRepository.findByAmenities(amenities);

        return hotels.stream()
                .map(hotel -> new HotelResponseDTO(
                        hotel.getId(),
                        hotel.getName(),
                        hotel.getLocation(),
                        hotel.getAmenities()
                                .stream()
                                .map(a -> a.getName())
                                .toList()
                ))
                .toList();
    }

    // ✅ MAP VIEW
    @Override
    public String getMapView() {
        return "Map view loaded successfully";
    }

    // ✅ TAX BREAKDOWN
    @Override
    public String taxBreakdown(double amount) {
        double tax = amount * 0.18;
        return "Base: " + amount + ", Tax: " + tax + ", Total: " + (amount + tax);
    }

    // ✅ LATE CHECKOUT
    @Override
    public String requestLateCheckout(Long bookingId, String reason) {
        return "Late checkout requested for booking " + bookingId + " due to " + reason;
    }
}
