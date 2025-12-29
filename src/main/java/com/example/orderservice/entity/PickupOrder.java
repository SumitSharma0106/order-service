package com.example.orderservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "pickup_orders")
@Data
public class PickupOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trackingNumber;
    private String customerName;
    private String addressLine1;
    private String city;
    private String state;
    private String zip;
    private LocalDate pickupDate;

    private String confirmationNumber;
    private String status;

}
