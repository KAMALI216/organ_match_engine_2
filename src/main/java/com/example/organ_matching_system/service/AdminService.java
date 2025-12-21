package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Admin;
import com.example.organ_matching_system.entity.Donor;
import com.example.organ_matching_system.entity.Matches;
import com.example.organ_matching_system.entity.Notification;
import com.example.organ_matching_system.entity.Recipient;
import com.example.organ_matching_system.repository.AdminRepository;
import com.example.organ_matching_system.repository.DonorRepository;
import com.example.organ_matching_system.repository.MatchesRepository;
import com.example.organ_matching_system.repository.NotificationRepository;
import com.example.organ_matching_system.repository.RecipientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private RecipientRepository recipientRepository;

    @Autowired
    private MatchesRepository matchesRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    // 🔹 Admin Registration
    public Admin registerAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    // 🔹 Admin Login
    public boolean login(String username, String password) {
        Optional<Admin> admin = adminRepository.findByUsername(username);
        return admin.isPresent() && admin.get().getPassword().equals(password);
    }

    // 🔹 View all donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // 🔹 View all recipients
    public List<Recipient> getAllRecipients() {
        return recipientRepository.findAll();
    }

    // 🔹 View all matches
    public List<Matches> getAllMatches() {
        return matchesRepository.findAll();
    }

    // 🔹 Approve / Reject Match
    public Matches updateMatchStatus(Integer matchId, String status) {
        Matches match = matchesRepository.findById(matchId)
                .orElseThrow(() -> new RuntimeException("Match not found with id: " + matchId));

        match.setMatchStatus(status);
        Matches updatedMatch = matchesRepository.save(match);

        // 🔔 Create Notification
        Notification notification = new Notification();
        notification.setRecipientType("RECIPIENT");
        notification.setRecipientId(match.getRecipient().getRecipientId());
        notification.setMessage("Your organ match status is updated to: " + status);
        notification.setSentVia("EMAIL");

        notificationRepository.save(notification);

        return updatedMatch;
    }
}
