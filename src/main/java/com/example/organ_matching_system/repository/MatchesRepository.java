package com.example.organ_matching_system.repository;

import com.example.organ_matching_system.entity.Matches;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchesRepository extends JpaRepository<Matches, Integer> {

    // 🔹 Find matches by status (PENDING / APPROVED / REJECTED)
    List<Matches> findByMatchStatus(String matchStatus);

    // 🔹 Find matches by donor
    List<Matches> findByDonor_DonorId(Integer donorId);

    // 🔹 Find matches by recipient
    List<Matches> findByRecipient_RecipientId(Integer recipientId);
}
