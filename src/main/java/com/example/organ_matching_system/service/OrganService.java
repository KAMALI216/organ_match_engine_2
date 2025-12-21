package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Organ;
import com.example.organ_matching_system.repository.OrganRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganService {

    @Autowired
    private OrganRepository organRepository;

    // 🔹 Get all organs
    public List<Organ> getAllOrgans() {
        return organRepository.findAll();
    }

    // 🔹 Get available organs
    public List<Organ> getAvailableOrgans() {
        return organRepository.findByStatus("AVAILABLE");
    }

    // 🔹 Get organs by donor
    public List<Organ> getOrgansByDonor(Integer donorId) {
        return organRepository.findByDonor_DonorId(donorId);
    }

    // 🔹 Update organ status
    public Organ updateOrganStatus(Integer organId, String status) {
        Organ organ = organRepository.findById(organId)
                .orElseThrow(() -> new RuntimeException("Organ not found with ID: " + organId));
        organ.setStatus(status);
        return organRepository.save(organ);
    }
}
