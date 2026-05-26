package com.kallyan.servico_auditor_dlq.domain.service;

import com.kallyan.servico_auditor_dlq.domain.model.AuditRecord;
import com.kallyan.servico_auditor_dlq.domain.model.OrderEvent;
import com.kallyan.servico_auditor_dlq.domain.model.Severity;
import com.kallyan.servico_auditor_dlq.domain.port.in.AuditDlqMessagePort;
import com.kallyan.servico_auditor_dlq.domain.port.out.AuditRecordRepositoryPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuditDomainService implements AuditDlqMessagePort {

    private final AuditRecordRepositoryPort repositoryPort;
    private final ObjectMapper objectMapper;

    public AuditDomainService(AuditRecordRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public void audit(String rawPayload, String queueName) {
        OrderEvent event = deserialize(rawPayload);

        Severity severity = calcularSeveridade(event.totalItems());

        String resolvedQueueName = (event.getOrigin() != null && !event.getOrigin().trim().isEmpty())
                ? event.getOrigin()
                : queueName;

        AuditRecord record = new AuditRecord(
                UUID.randomUUID(),
                resolvedQueueName,
                rawPayload,
                Instant.now(),
                "PENDING_ANALYSIS",
                severity);

        repositoryPort.save(record);

        System.out.println("[AUDITORIA] Registro salvo com sucesso!");
        System.out.println("[AUDITORIA] errorId   : " + record.getErrorId());
        System.out.println("[AUDITORIA] fila      : " + record.getQueueName());
        System.out.println("[AUDITORIA] totalItens: " + event.totalItems());
        System.out.println("[AUDITORIA] severidade: " + severity);
        System.out.println("[AUDITORIA] status    : " + record.getStatus());
    }

    private Severity calcularSeveridade(int totalItens) {
        if (totalItens > 100) {
            return Severity.HIGH;
        } else if (totalItens >= 50) {
            return Severity.MEDIUM;
        } else {
            return Severity.LOW;
        }
    }

    private OrderEvent deserialize(String rawPayload) {
        try {
            return objectMapper.readValue(rawPayload, OrderEvent.class);
        } catch (Exception e) {
            System.err.println("[AUDITORIA] Payload inválido, registrando como evento vazio. Erro: " + e.getMessage());
            return new OrderEvent();
        }
    }
}
