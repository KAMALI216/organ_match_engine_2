package com.example.organ_matching_system.repository;
import com.example.organ_matching_system.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {

    List<Notification> findByRecipientTypeAndRecipientId(String recipientType, Integer recipientId);
}
