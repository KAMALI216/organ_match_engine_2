package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Donor;
import com.example.organ_matching_system.entity.Organ;
import com.example.organ_matching_system.repository.DonorRepository;
import com.example.organ_matching_system.repository.OrganRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private OrganRepository organRepository;

    // 🔹 Register a new donor
    public Donor registerDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    // 🔹 Get all donors (Admin use)
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // 🔹 Update donor consent
    public Donor updateConsent(Integer donorId, Boolean consent) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + donorId));
        donor.setConsent(consent);
        return donorRepository.save(donor);
    }

    // 🔹 Add organ for a donor
    public Organ addOrgan(Integer donorId, Organ organ) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + donorId));
        organ.setDonor(donor);
        return organRepository.save(organ);
    }

    // 🔹 Get all organs of a donor
    public List<Organ> getOrgansByDonor(Integer donorId) {
        return organRepository.findByDonor_DonorId(donorId);
    }
}
