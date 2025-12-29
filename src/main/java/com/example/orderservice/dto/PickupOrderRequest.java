package com.example.orderservice.dto;

import lombok.Data;

@Data
public class PickupOrderRequest {
    private String trackingNumber;
    private String customerName;
    private String addressLine1;
    private String city;
    private String state;
    private String zip;
    // ISO date, e.g. 2025-01-15
    private String pickupDate;

}
