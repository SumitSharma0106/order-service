package com.example.orderservice.repository;

import com.example.orderservice.entity.PickupOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PickupOrderRepository extends JpaRepository<PickupOrder, Long> {

    Optional<PickupOrder> findByTrackingNumber(String trackingNumber);
}
