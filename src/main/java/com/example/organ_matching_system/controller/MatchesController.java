package com.example.organ_matching_system.controller;

import com.example.organ_matching_system.entity.Matches;
import com.example.organ_matching_system.service.MatchesService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:3000")
public class MatchesController {

    @Autowired
    private MatchesService matchesService;

    // 🔹 Create new match
    @PostMapping("/create")
    public Matches createMatch(@RequestBody Matches match) {
        return matchesService.createMatch(match);
    }

    // 🔹 Get all matches
    @GetMapping("/all")
    public List<Matches> getAllMatches() {
        return matchesService.getAllMatches();
    }

    // 🔹 Get match by ID
    @GetMapping("/{id}")
    public Matches getMatchById(@PathVariable Integer id) {
        return matchesService.getMatchById(id);
    }

    // 🔹 Get matches by status
    @GetMapping("/status/{status}")
    public List<Matches> getMatchesByStatus(@PathVariable String status) {
        return matchesService.getMatchesByStatus(status);
    }

    // 🔹 Get matches by donor
    @GetMapping("/donor/{donorId}")
    public List<Matches> getMatchesByDonor(@PathVariable Integer donorId) {
        return matchesService.getMatchesByDonor(donorId);
    }

    // 🔹 Get matches by recipient
    @GetMapping("/recipient/{recipientId}")
    public List<Matches> getMatchesByRecipient(@PathVariable Integer recipientId) {
        return matchesService.getMatchesByRecipient(recipientId);
    }

    // 🔹 Update match status (Admin)
    @PutMapping("/{matchId}/status")
    public Matches updateMatchStatus(
            @PathVariable Integer matchId,
            @RequestParam String status) {

        return matchesService.updateMatchStatus(matchId, status);
    }
}
