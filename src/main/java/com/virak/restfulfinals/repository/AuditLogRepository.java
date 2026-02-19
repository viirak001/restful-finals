package com.virak.restfulfinals.repository;

import com.virak.restfulfinals.modelEntity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {
    List<AuditLog> findByUsername(String username);
    List<AuditLog> findByEntityName(String entityName);
}
