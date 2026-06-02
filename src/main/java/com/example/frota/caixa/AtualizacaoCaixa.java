package com.example.frota.caixa;

import jakarta.validation.constraints.Positive;

public record AtualizacaoCaixa(
        Long id,
        @Positive int altura,
        @Positive int largura,
        @Positive int comprimento,
        String material) {}
