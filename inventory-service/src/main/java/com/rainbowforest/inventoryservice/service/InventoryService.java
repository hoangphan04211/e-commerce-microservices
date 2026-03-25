package com.rainbowforest.inventoryservice.service;

import java.util.List;

import com.rainbowforest.inventoryservice.entity.Inventory;

public interface InventoryService {
    public List<Inventory> getAllInventory();
    public Inventory getInventoryByProductId(Long productId);
    public Inventory addInventory(Inventory inventory);
    public void deleteInventory(Long inventoryId);
    public Inventory updateQuantity(Long productId, int quantity);
}
