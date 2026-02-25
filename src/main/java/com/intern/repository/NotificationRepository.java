package com.intern.repository;

import com.intern.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Custom query to find notifications for a specific user ID
    List<Notification> findByUserId(Long userId);
}
