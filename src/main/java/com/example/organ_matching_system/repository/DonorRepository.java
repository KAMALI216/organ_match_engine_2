package com.example.organ_matching_system.repository;

import com.example.organ_matching_system.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonorRepository extends JpaRepository<Donor, Integer> {
}
