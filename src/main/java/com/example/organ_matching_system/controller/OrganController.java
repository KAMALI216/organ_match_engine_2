package com.example.organ_matching_system.controller;

import com.example.organ_matching_system.entity.Organ;
import com.example.organ_matching_system.service.OrganService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organ")
@CrossOrigin(origins = "http://localhost:3000")
public class OrganController {

    @Autowired
    private OrganService organService;

    // 🔹 Get all organs (Admin)
    @GetMapping("/all")
    public List<Organ> getAllOrgans() {
        return organService.getAllOrgans();
    }

    // 🔹 Get available organs (Recipients)
    @GetMapping("/available")
    public List<Organ> getAvailableOrgans() {
        return organService.getAvailableOrgans();
    }

    // 🔹 Get organs by donor
    @GetMapping("/donor/{donorId}")
    public List<Organ> getOrgansByDonor(@PathVariable Integer donorId) {
        return organService.getOrgansByDonor(donorId);
    }

    // 🔹 Update organ status (Admin)
    @PutMapping("/{organId}/status")
    public Organ updateOrganStatus(
            @PathVariable Integer organId,
            @RequestParam String status) {
        return organService.updateOrganStatus(organId, status);
    }
}
