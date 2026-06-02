package com.example.frota.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

// TOPICO 4: Listener assincrono (@Async = thread separada, nao bloqueia a requisicao)
// TOPICO 2: Em producao com Kafka rodando, injetaria KafkaTemplate e publicaria eventos
@Component
public class FrotaEventListener {

    private static final Logger log = LoggerFactory.getLogger(FrotaEventListener.class);

    // TOPICO 4: executa em thread separada apos salvar caminhao
    @Async
    @EventListener
    public void aoCaminhaoSalvo(CaminhaoSalvoEvent evento) {
        var c = evento.getCaminhao();
        log.info("[ASYNC - TOPICO 4] Caminhao salvo em thread separada: placa={}, modelo={}",
                c.getPlaca(), c.getModelo());
        // TOPICO 2: aqui publicaria no Kafka em producao:
        // kafkaTemplate.send("frota.caminhao.registrado", id, evento);
        log.info("[KAFKA - TOPICO 2] Em producao: publicaria no topico frota.caminhao.registrado");
    }

    // TOPICO 4: executa em thread separada apos criar marca
    @Async
    @EventListener
    public void aoMarcaCriada(MarcaCriadaEvent evento) {
        var m = evento.getMarca();
        log.info("[ASYNC - TOPICO 4] Marca criada em thread separada: nome={}, pais={}",
                m.getNome(), m.getPais());
        log.info("[KAFKA - TOPICO 2] Em producao: publicaria no topico frota.marca.criada");
    }
}
