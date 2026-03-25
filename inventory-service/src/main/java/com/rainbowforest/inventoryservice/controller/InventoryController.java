package com.rainbowforest.inventoryservice.controller;

import com.rainbowforest.inventoryservice.entity.Inventory;
import com.rainbowforest.inventoryservice.http.header.HeaderGenerator;
import com.rainbowforest.inventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;
    
    @Autowired
    private HeaderGenerator headerGenerator;

    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventory(){
        List<Inventory> inventoryList =  inventoryService.getAllInventory();
        return new ResponseEntity<List<Inventory>>(
                inventoryList,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Inventory> getInventoryByProductId(@PathVariable("productId") Long productId){
        Inventory inventory = inventoryService.getInventoryByProductId(productId);
        if(inventory != null) {
            return new ResponseEntity<Inventory>(
                    inventory,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<Inventory>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Inventory> updateQuantity(@PathVariable("productId") Long productId, @RequestParam("quantity") int quantity, HttpServletRequest request){
        Inventory inventory = inventoryService.updateQuantity(productId, quantity);
        return new ResponseEntity<Inventory>(
                inventory,
                headerGenerator.getHeadersForSuccessPostMethod(request, inventory.getId()),
                HttpStatus.OK);
    }
}
