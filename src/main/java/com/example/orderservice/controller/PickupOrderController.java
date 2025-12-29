package com.example.orderservice.controller;

import com.example.orderservice.dto.PickupOrderRequest;
import com.example.orderservice.dto.PickupOrderResponse;
import com.example.orderservice.entity.PickupOrder;
import com.example.orderservice.service.PickupOrderService;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/pickup")
public class PickupOrderController {

    private static final Logger log = LoggerFactory.getLogger(PickupOrderController.class);

    private final PickupOrderService pickupOrderService;

    public PickupOrderController(PickupOrderService pickupOrderService) {
        this.pickupOrderService = pickupOrderService;
    }

    @PostMapping
    @Observed(name = "orderService.gateway")
    public ResponseEntity<PickupOrderResponse> createPickup(@RequestBody PickupOrderRequest request) {
        log.info("Received pickup order request");
        PickupOrderResponse response = pickupOrderService.createPickupOrder(request);
        log.info("Responding with confirmationNumber={}", response.getConfirmationNumber());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{trackingNumber}")
    public ResponseEntity<PickupOrder> getPickup(@PathVariable String trackingNumber) {
        log.info("Received GET request for trackingNumber={}", trackingNumber);

        PickupOrder response = pickupOrderService.getPickup(trackingNumber);

        return ResponseEntity.ok(response);
    }
}
