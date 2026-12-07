package com.soda3x.atc.audit;

import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {
    private final AuditEventRepository repository;
    private final AuditService auditService;

    public AuditController(AuditEventRepository repository, AuditService auditService) {
        this.repository = repository;
        this.auditService = auditService;
    }

    @GetMapping
    public List<AuditEvent> events(Authentication authentication) {
        auditService.record(authentication, "AUDIT_VIEW", "Viewed audit events");
        return repository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }
}
