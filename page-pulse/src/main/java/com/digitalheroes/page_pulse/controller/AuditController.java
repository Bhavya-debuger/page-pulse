package com.digitalheroes.page_pulse.controller;

import com.digitalheroes.page_pulse.dto.AuditData;
import com.digitalheroes.page_pulse.dto.AuditRequest;
import com.digitalheroes.page_pulse.dto.AuditResponse;
import com.digitalheroes.page_pulse.dto.AuditResult;
import com.digitalheroes.page_pulse.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @PostMapping("/audit")
    public ResponseEntity<?> handleAudit(@RequestBody AuditRequest request) {
        if (request == null || request.getUrl() == null || request.getUrl().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "ERROR: Please provide a valid URL."));
        }

        AuditResult auditResult = auditService.performAudit(request.getUrl());

        if (auditResult.getStatusMessage() == null || auditResult.getStatusMessage().startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(Map.of("message", auditResult.getStatusMessage()));
        }

        AuditData auditData = new AuditData(
                auditResult.getTitle(),
                auditResult.getMetaDescription(),
                auditResult.getH1Count(),
                auditResult.getImagesWithoutAlt(),
                auditResult.getApproximateWordCount()
        );

        AuditResponse response = new AuditResponse(
                true,
                auditResult.getUrl(),
                200,
                auditResult.getLoadTimeMs(),
                auditData
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Page Pulse API is active.");
    }
}
