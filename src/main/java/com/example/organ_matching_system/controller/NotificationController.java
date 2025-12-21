package com.example.organ_matching_system.controller;

import com.example.organ_matching_system.entity.Notification;
import com.example.organ_matching_system.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notification")
@CrossOrigin(origins = "http://localhost:3000")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // 🔹 Create a notification
    @PostMapping("/create")
    public Notification createNotification(@RequestBody Notification notification) {
        return notificationService.createNotification(notification);
    }

    // 🔹 Get notifications for a recipient (donor or recipient)
    @GetMapping("/get")
    public List<Notification> getNotifications(
            @RequestParam String recipientType,
            @RequestParam Integer recipientId) {
        return notificationService.getNotifications(recipientType, recipientId);
    }
}
