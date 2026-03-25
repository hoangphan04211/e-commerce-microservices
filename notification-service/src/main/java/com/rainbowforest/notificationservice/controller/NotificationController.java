package com.rainbowforest.notificationservice.controller;

import com.rainbowforest.notificationservice.entity.Notification;
import com.rainbowforest.notificationservice.http.header.HeaderGenerator;
import com.rainbowforest.notificationservice.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private HeaderGenerator headerGenerator;

    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications(){
        List<Notification> notifications =  notificationService.getAllNotifications();
        return new ResponseEntity<List<Notification>>(
                notifications,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> getNotificationsByUserId(@PathVariable("userId") Long userId){
        List<Notification> notifications = notificationService.getNotificationsByUserId(userId);
        return new ResponseEntity<List<Notification>>(
                notifications,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Notification> addNotification(@RequestBody Notification notification, HttpServletRequest request){
        Notification newNotification = notificationService.addNotification(notification);
        return new ResponseEntity<Notification>(
                newNotification,
                headerGenerator.getHeadersForSuccessPostMethod(request, newNotification.getId()),
                HttpStatus.CREATED);
    }
}
