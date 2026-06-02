package com.example.frota.manutencao;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public record DadosManutencao(
        Long id,
        @NotNull(message = "Caminhão é obrigatório") Long caminhaoId,
        @NotNull(message = "Cliente é obrigatório") Long clienteId,
        @NotNull(message = "Tipo é obrigatório") TipoManutencao tipo,
        StatusManutencao status,
        @NotBlank(message = "Descrição é obrigatória") String descricao,
        @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataAgendada,
        String observacoes) {}
