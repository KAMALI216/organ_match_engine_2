package com.example.organ_matching_system.controller;

import com.example.organ_matching_system.entity.Admin;
import com.example.organ_matching_system.entity.Donor;
import com.example.organ_matching_system.entity.Matches;
import com.example.organ_matching_system.entity.Recipient;
import com.example.organ_matching_system.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000") // Allow requests from React frontend
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 🔹 Register Admin
    @PostMapping("/register")
    public Admin register(@RequestBody Admin admin) {
        return adminService.registerAdmin(admin);
    }

    // 🔹 Login Admin
    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        boolean success = adminService.login(admin.getUsername(), admin.getPassword());
        return success ? "Login Successful" : "Invalid Credentials";
    }

    // 🔹 View all donors
    @GetMapping("/donors")
    public List<Donor> getAllDonors() {
        return adminService.getAllDonors();
    }

    // 🔹 View all recipients
    @GetMapping("/recipients")
    public List<Recipient> getAllRecipients() {
        return adminService.getAllRecipients();
    }

    // 🔹 View all matches
    @GetMapping("/matches")
    public List<Matches> getAllMatches() {
        return adminService.getAllMatches();
    }

    // 🔹 Approve / Reject a match
    @PutMapping("/match/{matchId}/status")
    public Matches updateMatchStatus(
            @PathVariable Integer matchId,
            @RequestParam String status) {

        return adminService.updateMatchStatus(matchId, status);
    }
}
