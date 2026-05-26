package com.kallyan.servico_auditor_dlq.infrastructure.adapter.in.sqs;

import com.kallyan.servico_auditor_dlq.domain.port.in.AuditDlqMessagePort;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SqsDlqListenerAdapter {

    private final AuditDlqMessagePort auditDlqMessagePort;

    @Value("${queue.dlq-name}")
    private String queueName;

    public SqsDlqListenerAdapter(AuditDlqMessagePort auditDlqMessagePort) {
        this.auditDlqMessagePort = auditDlqMessagePort;
    }

    @SqsListener("${queue.dlq-name}")
    public void listen(String rawPayload) {
        System.out.println("=================================================");
        System.out.println("[SQS-DLQ] Mensagem recebida da fila: " + queueName);
        System.out.println("[SQS-DLQ] Payload: " + rawPayload);
        System.out.println("=================================================");

        auditDlqMessagePort.audit(rawPayload, queueName);
    }
}
