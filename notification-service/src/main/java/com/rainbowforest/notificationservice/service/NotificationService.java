package com.rainbowforest.notificationservice.service;

import java.util.List;

import com.rainbowforest.notificationservice.entity.Notification;

public interface NotificationService {
    public List<Notification> getAllNotifications();
    public List<Notification> getNotificationsByUserId(Long userId);
    public Notification addNotification(Notification notification);
    public void deleteNotification(Long notificationId);
}
