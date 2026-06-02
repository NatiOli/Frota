package com.example.frota.marca;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroMarca(
        @NotBlank(message = "Nome é obrigatório") String nome,
        String pais) {}
