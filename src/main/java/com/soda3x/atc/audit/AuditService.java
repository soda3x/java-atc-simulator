package com.soda3x.atc.audit;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    private final AuditEventRepository repository;

    public AuditService(AuditEventRepository repository) { this.repository = repository; }

    public void record(Authentication authentication, String action, String details) {
        String actor = authentication == null ? "anonymous" : authentication.getName();
        repository.save(new AuditEvent(actor, action, details));
    }
}
