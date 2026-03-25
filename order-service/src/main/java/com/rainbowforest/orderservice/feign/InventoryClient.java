package com.rainbowforest.orderservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/api/inventory/{productId}")
    Object getInventoryByProductId(@PathVariable("productId") Long productId);

    @PutMapping("/api/inventory/{productId}")
    Object updateQuantity(@PathVariable("productId") Long productId, @RequestParam("quantity") int quantity);
}
