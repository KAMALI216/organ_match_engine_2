package com.example.organ_matching_system.controller;


import com.example.organ_matching_system.entity.*;
import com.example.organ_matching_system.service.RecipientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipient")
@CrossOrigin(origins = "http://localhost:3000")
public class RecipientController {

    @Autowired
    private RecipientService recipientService;

    // 🔹 Register recipient
    @PostMapping("/register")
    public Recipient register(@RequestBody Recipient recipient) {
        return recipientService.registerRecipient(recipient);
    }

    // 🔹 View all recipients (Admin use)
    @GetMapping("/all")
    public List<Recipient> getAllRecipients() {
        return recipientService.getAllRecipients();
    }

    // 🔹 View available organs
    @GetMapping("/organs")
    public List<Organ> viewAvailableOrgans() {
        return recipientService.getAvailableOrgans();
    }

    // 🔹 View match status
    @GetMapping("/{recipientId}/matches")
    public List<Matches> viewMatches(@PathVariable Integer recipientId) {
        return recipientService.getRecipientMatches(recipientId);
    }

    // 🔹 View notifications
    @GetMapping("/{recipientId}/notifications")
    public List<Notification> viewNotifications(@PathVariable Integer recipientId) {
        return recipientService.getNotifications(recipientId);
    }
}
