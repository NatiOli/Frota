package com.example.frota.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// TOPICO 2: Em producao (com Kafka rodando), este consumer escutaria os topicos
// Como o Kafka esta desabilitado em dev, os @KafkaListener estao comentados
// Para habilitar: suba o Kafka via docker-compose e remova o exclude no application.properties
@Component
public class FrotaKafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(FrotaKafkaConsumer.class);

    // TOPICO 2: Descomente quando Kafka estiver rodando
    // @KafkaListener(topics = "frota.caminhao.registrado", groupId = "frota-group")
    public void consumirCaminhaoRegistrado(CaminhaoRegistradoKafkaEvent evento) {
        log.info("[KAFKA CONSUMER - TOPICO 2] Novo caminhao: placa={}, modelo={}",
                evento.placa(), evento.modelo());
    }

    // @KafkaListener(topics = "frota.marca.criada", groupId = "frota-group")
    public void consumirMarcaCriada(String nomeMarca) {
        log.info("[KAFKA CONSUMER - TOPICO 2] Nova marca: {}", nomeMarca);
    }
}
