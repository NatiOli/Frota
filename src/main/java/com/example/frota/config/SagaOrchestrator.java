package com.example.frota.config;

import com.example.frota.events.CaminhaoSalvoEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

// TOPICO 5: Saga por Coreografia (Choreography-based Saga)
// Em producao com Kafka: cada servico publica e consome eventos de compensacao
// Em desenvolvimento: demonstrado via eventos Spring internos
@Component
public class SagaOrchestrator {

    private static final Logger log = LoggerFactory.getLogger(SagaOrchestrator.class);

    // TOPICO 5: Escuta o evento de caminhao salvo e simula os passos da Saga
    @Async
    @EventListener
    public void processarSaga(CaminhaoSalvoEvent evento) {
        var c = evento.getCaminhao();
        log.info("[SAGA - TOPICO 5] Iniciando saga para caminhao: id={}, placa={}",
                c.getId(), c.getPlaca());
        try {
            validarRegrasDeSaga(c.getId(), c.getMarca() != null ? c.getMarca().getId() : null);
            log.info("[SAGA - TOPICO 5] Saga CONFIRMADA para caminhao: {}", c.getId());
            // Em producao: kafkaTemplate.send("frota.saga.confirmado", ...)
        } catch (Exception e) {
            log.error("[SAGA - TOPICO 5] Saga COMPENSADA (rollback) para caminhao {}: {}",
                    c.getId(), e.getMessage());
            // Em producao: kafkaTemplate.send("frota.saga.compensacao", ...)
        }
    }

    private void validarRegrasDeSaga(Long caminhaoId, Long marcaId) {
        if (marcaId == null) {
            throw new IllegalStateException("Marca invalida — saga nao pode prosseguir");
        }
        log.info("[SAGA - TOPICO 5] Validacoes OK: caminhao={}, marca={}", caminhaoId, marcaId);
    }
}
