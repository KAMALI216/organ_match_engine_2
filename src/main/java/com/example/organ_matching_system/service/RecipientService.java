package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Matches;
import com.example.organ_matching_system.entity.Notification;
import com.example.organ_matching_system.entity.Organ;
import com.example.organ_matching_system.entity.Recipient;
import com.example.organ_matching_system.repository.MatchesRepository;
import com.example.organ_matching_system.repository.NotificationRepository;
import com.example.organ_matching_system.repository.OrganRepository;
import com.example.organ_matching_system.repository.RecipientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipientService {

    @Autowired
    private RecipientRepository recipientRepository;

    @Autowired
    private OrganRepository organRepository;

    @Autowired
    private MatchesRepository matchesRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    // 🔹 Register a new recipient
    public Recipient registerRecipient(Recipient recipient) {
        return recipientRepository.save(recipient);
    }

    // 🔹 Get all recipients (for admin use)
    public List<Recipient> getAllRecipients() {
        return recipientRepository.findAll();
    }

    // 🔹 Get available organs
    public List<Organ> getAvailableOrgans() {
        return organRepository.findByStatus("AVAILABLE");
    }

    // 🔹 Get matches for a specific recipient
    public List<Matches> getRecipientMatches(Integer recipientId) {
        return matchesRepository.findByRecipient_RecipientId(recipientId);
    }

    // 🔹 Get notifications for a specific recipient
    public List<Notification> getNotifications(Integer recipientId) {
        return notificationRepository.findByRecipientTypeAndRecipientId("RECIPIENT", recipientId);
    }
}
