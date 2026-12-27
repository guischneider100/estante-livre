package com.estantelivre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog,Long> {
    
}
