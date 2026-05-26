package com.kallyan.servico_auditor_dlq.domain.port.in;

public interface AuditDlqMessagePort {

    void audit(String rawPayload, String queueName);
}
