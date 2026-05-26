package com.kallyan.servico_auditor_dlq.domain.port.out;

import com.kallyan.servico_auditor_dlq.domain.model.AuditRecord;

public interface AuditRecordRepositoryPort {

    void save(AuditRecord record);
}
