package com.example.organ_matching_system.controller;

import com.example.organ_matching_system.entity.Donor;
import com.example.organ_matching_system.entity.Organ;
import com.example.organ_matching_system.service.DonorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donor")
@CrossOrigin(origins = "http://localhost:3000") // Allow requests from React frontend
public class DonorController {

    @Autowired
    private DonorService donorService;

    // 🔹 Register a new donor
    @PostMapping("/register")
    public Donor registerDonor(@RequestBody Donor donor) {
        return donorService.registerDonor(donor);
    }

    // 🔹 Get all donors (for admin use)
    @GetMapping("/all")
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    // 🔹 Update donor consent
    @PutMapping("/{donorId}/consent")
    public Donor updateConsent(
            @PathVariable Integer donorId,
            @RequestParam Boolean consent) {
        return donorService.updateConsent(donorId, consent);
    }

    // 🔹 Add an organ for a donor
    @PostMapping("/{donorId}/organ")
    public Organ addOrgan(
            @PathVariable Integer donorId,
            @RequestBody Organ organ) {
        return donorService.addOrgan(donorId, organ);
    }

    // 🔹 Get all organs of a donor
    @GetMapping("/{donorId}/organs")
    public List<Organ> getDonorOrgans(@PathVariable Integer donorId) {
        return donorService.getOrgansByDonor(donorId);
    }
}
