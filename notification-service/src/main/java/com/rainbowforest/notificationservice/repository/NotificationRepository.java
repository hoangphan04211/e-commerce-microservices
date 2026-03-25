package com.rainbowforest.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.rainbowforest.notificationservice.entity.Notification;
import java.util.Optional;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    public java.util.List<Notification> findByUserId(Long userId);
}
