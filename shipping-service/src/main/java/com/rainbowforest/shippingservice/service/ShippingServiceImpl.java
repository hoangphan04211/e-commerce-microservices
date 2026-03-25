package com.rainbowforest.shippingservice.service;

import com.rainbowforest.shippingservice.entity.Shipping;
import com.rainbowforest.shippingservice.repository.ShippingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ShippingServiceImpl implements ShippingService {

    @Autowired
    private ShippingRepository shippingRepository;

    @Override
    public List<Shipping> getAllShippingRecords() {
        return shippingRepository.findAll();
    }

    @Override
    public Shipping getShippingByOrderId(Long orderId) {
        return shippingRepository.findByOrderId(orderId).orElse(null);
    }

    @Override
    public Shipping updateShippingStatus(Shipping shipping) {
        if(shipping.getTrackingNumber() == null) {
            shipping.setTrackingNumber("TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        if(shipping.getUpdatedAt() == null) {
            shipping.setUpdatedAt(java.time.LocalDateTime.now());
        }
        return shippingRepository.save(shipping);
    }
}
