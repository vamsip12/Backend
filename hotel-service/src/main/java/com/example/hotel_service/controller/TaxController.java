package com.example.hotel_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaxController {

    @GetMapping("/tax/breakdown")
    public Map<String, Double> getTaxBreakdown(@RequestParam double amount) {

        Map<String, Double> taxDetails = new HashMap<>();

        taxDetails.put("Base Amount", amount);
        taxDetails.put("GST (12%)", amount * 0.12);
        taxDetails.put("Service Tax (5%)", amount * 0.05);
        taxDetails.put("Total Amount", amount * 1.17);

        return taxDetails;
    }
}
