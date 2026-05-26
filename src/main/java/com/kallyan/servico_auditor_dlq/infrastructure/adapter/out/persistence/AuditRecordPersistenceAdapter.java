package com.kallyan.servico_auditor_dlq.infrastructure.adapter.out.persistence;

import com.kallyan.servico_auditor_dlq.domain.model.AuditRecord;
import com.kallyan.servico_auditor_dlq.domain.port.out.AuditRecordRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class AuditRecordPersistenceAdapter implements AuditRecordRepositoryPort {

    private final AuditRecordJpaRepository jpaRepository;

    public AuditRecordPersistenceAdapter(AuditRecordJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(AuditRecord record) {
        AuditRecordEntity entity = toEntity(record);
        jpaRepository.save(entity);
    }

    private AuditRecordEntity toEntity(AuditRecord record) {
        return new AuditRecordEntity(
                record.getErrorId(),
                record.getQueueName(),
                record.getPayload(),
                record.getTimestamp(),
                record.getStatus(),
                record.getSeverity()
        );
    }
}
