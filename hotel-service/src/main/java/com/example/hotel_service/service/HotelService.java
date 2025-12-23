package com.example.hotel_service.service;

import com.example.hotel_service.dto.HotelResponseDTO;
import java.util.List;

public interface HotelService {

    List<HotelResponseDTO> filterHotels(List<String> amenities);

    String getMapView();

    String taxBreakdown(double amount);

    String requestLateCheckout(Long bookingId, String reason);
}
