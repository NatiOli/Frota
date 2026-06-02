package com.example.frota.cpfvalidator.service;

import org.springframework.stereotype.Service;
import com.example.frota.cpfvalidator.exception.CpfInvalidException;

@Service
public class CpfValidationService {

    public boolean isValid(String cpf, boolean acceptFormatted) {
        if (cpf == null || cpf.isBlank()) return false;
        String cpfLimpo = acceptFormatted ? cpf.replaceAll("[^0-9]", "") : cpf;
        if (cpfLimpo.length() != 11) return false;
        if (cpfLimpo.matches("(\\d)\\1{10}")) return false;
        return validarDigitos(cpfLimpo);
    }

    public boolean isValid(String cpf) {
        return isValid(cpf, true);
    }

    private boolean validarDigitos(String cpf) {
        try {
            int d1 = calcularDigito(cpf, 10);
            int d2 = calcularDigito(cpf, 11);
            return d1 == Character.getNumericValue(cpf.charAt(9))
                && d2 == Character.getNumericValue(cpf.charAt(10));
        } catch (Exception e) {
            return false;
        }
    }

    private int calcularDigito(String cpf, int peso) {
        int soma = 0;
        for (int i = 0; i < peso - 1; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (peso - i);
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    public String formatar(String cpf) {
        if (!isValid(cpf)) throw new CpfInvalidException("CPF inválido: " + cpf);
        String c = cpf.replaceAll("[^0-9]", "");
        return String.format("%s.%s.%s-%s",
                c.substring(0, 3), c.substring(3, 6),
                c.substring(6, 9), c.substring(9, 11));
    }

    public String removerFormatacao(String cpf) {
        return cpf == null ? null : cpf.replaceAll("[^0-9]", "");
    }
}
