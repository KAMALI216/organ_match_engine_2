package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Notification;
import com.example.organ_matching_system.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    // 🔹 Create a notification
    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    // 🔹 Get notifications for a recipient (donor or recipient)
    public List<Notification> getNotifications(String recipientType, Integer recipientId) {
        return notificationRepository.findByRecipientTypeAndRecipientId(recipientType, recipientId);
    }
}
