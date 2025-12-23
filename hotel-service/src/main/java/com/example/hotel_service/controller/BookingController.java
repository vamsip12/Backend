package com.example.hotel_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {

    @PostMapping("/booking/late-checkout")
    public String requestLateCheckout(
            @RequestParam Long bookingId,
            @RequestParam String reason) {

        return "Late checkout request submitted successfully for booking ID: " + bookingId;
    }
}
