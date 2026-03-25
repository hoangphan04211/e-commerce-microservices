package com.rainbowforest.shippingservice.controller;

import com.rainbowforest.shippingservice.entity.Shipping;
import com.rainbowforest.shippingservice.http.header.HeaderGenerator;
import com.rainbowforest.shippingservice.service.ShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    @Autowired
    private ShippingService shippingService;
    
    @Autowired
    private HeaderGenerator headerGenerator;

    @GetMapping
    public ResponseEntity<List<Shipping>> getAllShippingRecords(){
        List<Shipping> records =  shippingService.getAllShippingRecords();
        return new ResponseEntity<List<Shipping>>(
                records,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<Shipping> getShippingByOrderId(@PathVariable Long orderId){
        Shipping record = shippingService.getShippingByOrderId(orderId);
        return new ResponseEntity<Shipping>(
                record,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Shipping> createOrUpdateShipping(@RequestBody Shipping shipping, HttpServletRequest request){
        Shipping newRecord = shippingService.updateShippingStatus(shipping);
        return new ResponseEntity<Shipping>(
                newRecord,
                headerGenerator.getHeadersForSuccessPostMethod(request, newRecord.getId()),
                HttpStatus.CREATED);
    }
}
