package com.example.organ_matching_system.repository;

import com.example.organ_matching_system.entity.Organ;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrganRepository extends JpaRepository<Organ, Integer> {

    // Get all organs by status (AVAILABLE, MATCHED, TRANSPLANTED)
    List<Organ> findByStatus(String status);

    // Get organs by donor ID
    List<Organ> findByDonor_DonorId(Integer donorId);
}
