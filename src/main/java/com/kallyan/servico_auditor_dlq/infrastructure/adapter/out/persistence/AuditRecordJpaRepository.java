package com.kallyan.servico_auditor_dlq.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AuditRecordJpaRepository extends JpaRepository<AuditRecordEntity, UUID> {
}
