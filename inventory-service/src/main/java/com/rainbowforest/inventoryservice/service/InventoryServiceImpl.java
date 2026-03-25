package com.rainbowforest.inventoryservice.service;

import com.rainbowforest.inventoryservice.entity.Inventory;
import com.rainbowforest.inventoryservice.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @Override
    public Inventory getInventoryByProductId(Long productId) {
        return inventoryRepository.findByProductId(productId).orElse(null);
    }

    @Override
    public Inventory addInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    @Override
    public void deleteInventory(Long inventoryId) {
        inventoryRepository.deleteById(inventoryId);
    }

    @Override
    public Inventory updateQuantity(Long productId, int quantity) {
        Inventory inventory = inventoryRepository.findByProductId(productId).orElse(new Inventory());
        if (inventory.getId() == null) {
            inventory.setProductId(productId);
        }
        inventory.setQuantity(quantity);
        return inventoryRepository.save(inventory);
    }
}
