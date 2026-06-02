package com.example.frota.events;

import java.time.LocalDateTime;

// TOPICO 2: DTO serializado e enviado ao Kafka
public record CaminhaoRegistradoKafkaEvent(
        Long caminhaoId,
        String placa,
        String modelo,
        Long marcaId,
        LocalDateTime ocorridoEm) {}
