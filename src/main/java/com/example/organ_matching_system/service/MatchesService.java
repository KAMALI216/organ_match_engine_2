package com.example.organ_matching_system.service;

import com.example.organ_matching_system.entity.Matches;
import com.example.organ_matching_system.repository.MatchesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchesService {

    @Autowired
    private MatchesRepository matchesRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private AuditLogRepository auditLogRepository;

    // Existing CRUD methods remain unchanged...

    // 🔹 Run AI-driven matching process
    @Transactional
    public void runMatching() {
        String sql = "SELECT * FROM feasible_candidates";
        List<Map<String, Object>> candidates = jdbcTemplate.queryForList(sql);

        // Compute scores and select top matches (simplified example)
        Map<Integer, Map<String, Object>> topMatches = new HashMap<>();
        for (Map<String, Object> row : candidates) {
            Integer organId = (Integer) row.get("organ_id");
            double urgScore = Math.min(((Integer) row.get("urgency_level")) / 10.0, 1.0);
            long waitDays = ChronoUnit.DAYS.between(
                ((Date) row.get("waiting_since")).toLocalDate(),
                LocalDate.now()
            );
            double waitScore = Math.min(Math.max(waitDays / 365.0, 0), 1.0);
            double finalScore = 0.4*1.0 + 0.3*urgScore + 0.2*waitScore + 0.1*0.5;

            if (!topMatches.containsKey(organId) ||
                finalScore > (double) topMatches.get(organId).get("finalScore")) {
                row.put("finalScore", finalScore);
                topMatches.put(organId, row);
            }
        }

        // Insert into matches + audit_log
        for (Map<String, Object> matchRow : topMatches.values()) {
            Matches match = new Matches();
            match.setOrganId((Integer) matchRow.get("organ_id"));
            match.setDonorId((Integer) matchRow.get("donor_id"));
            match.setRecipientId((Integer) matchRow.get("recipient_id"));
            match.setCompatibilityScore((Double) matchRow.get("finalScore"));
            match.setMatchStatus("PENDING_APPROVAL");
            match.setMatchedDate(LocalDateTime.now());
            matchesRepository.save(match);

            AuditLog log = new AuditLog();
            log.setActionType("MATCH_RECOMMENDATION");
            log.setDetails("Scores: " + matchRow.toString());
            auditLogRepository.save(log);
        }
    }
}