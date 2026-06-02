package com.example.frota.cliente;

import com.example.frota.cpfvalidator.annotation.ValidCpf;
import jakarta.validation.constraints.*;

public record DadosCliente(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,

        // Componente da professora aplicado no DTO de cadastro
        @NotBlank(message = "CPF é obrigatório")
        @ValidCpf(message = "CPF inválido — verifique os dígitos")
        String cpf,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido") String email,

        @NotBlank(message = "Telefone é obrigatório") String telefone,
        String endereco) {}
