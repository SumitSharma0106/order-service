package com.example.orderservice.service;

import com.example.orderservice.dto.PickupOrderRequest;
import com.example.orderservice.dto.PickupOrderResponse;
import com.example.orderservice.entity.PickupOrder;
import com.example.orderservice.repository.PickupOrderRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class PickupOrderService {

    private static final Logger log = LoggerFactory.getLogger(PickupOrderService.class);

    private final PickupOrderRepository repository;
    private final Counter orderCounter;
    private final Timer processingTimer;

    public PickupOrderService(PickupOrderRepository repository, MeterRegistry meterRegistry) {
        this.repository = repository;

        this.orderCounter = Counter.builder("fedex.pickup.orders.created")
                .description("Number of FedEx pickup orders created")
                .register(meterRegistry);

        this.processingTimer = Timer.builder("fedex.pickup.orders.processing.time")
                .description("Time taken to process FedEx pickup orders")
                .register(meterRegistry);
    }


    public PickupOrderResponse createPickupOrder(PickupOrderRequest request) {
        return processingTimer.record(() -> {
            log.info("Processing pickup order for trackingNumber={}", request.getTrackingNumber());

            PickupOrder order = new PickupOrder();
            order.setTrackingNumber(request.getTrackingNumber());
            order.setCustomerName(request.getCustomerName());
            order.setAddressLine1(request.getAddressLine1());
            order.setCity(request.getCity());
            order.setState(request.getState());
            order.setZip(request.getZip());
            order.setPickupDate(LocalDate.parse(request.getPickupDate()));

            String confirmationNumber = UUID.randomUUID().toString();
            order.setConfirmationNumber(confirmationNumber);
            order.setStatus("CONFIRMED");

            repository.save(order);
            orderCounter.increment();

            log.info("Order persisted with confirmationNumber={}", confirmationNumber);

            return new PickupOrderResponse(
                    confirmationNumber,
                    "CONFIRMED",
                    "Pickup scheduled successfully"
            );
        });
    }

    public PickupOrder getPickup(String trackingNumber) {

        return repository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

}
