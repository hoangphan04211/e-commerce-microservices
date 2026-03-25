package com.rainbowforest.shippingservice.repository;

import com.rainbowforest.shippingservice.entity.Shipping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ShippingRepository extends JpaRepository<Shipping, Long> {
    public Optional<Shipping> findByOrderId(Long orderId);
}
