package com.rainbowforest.shippingservice.service;

import com.rainbowforest.shippingservice.entity.Shipping;
import java.util.List;

public interface ShippingService {
    public List<Shipping> getAllShippingRecords();
    public Shipping getShippingByOrderId(Long orderId);
    public Shipping updateShippingStatus(Shipping shipping);
}
