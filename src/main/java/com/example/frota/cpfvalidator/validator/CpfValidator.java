package com.example.frota.cpfvalidator.validator;

import com.example.frota.cpfvalidator.annotation.ValidCpf;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// Validator sem @Autowired — instancia o service diretamente
// O Spring nao consegue injetar beans em validators instanciados pelo Bean Validation
public class CpfValidator implements ConstraintValidator<ValidCpf, String> {

    private boolean formatted;
    private boolean required;

    @Override
    public void initialize(ValidCpf annotation) {
        this.formatted = annotation.formatted();
        this.required = annotation.required();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (!required && (value == null || value.isBlank())) return true;
        if (required && (value == null || value.isBlank())) return false;
        return validarCpf(value, formatted);
    }

    private boolean validarCpf(String cpf, boolean acceptFormatted) {
        String cpfLimpo = acceptFormatted ? cpf.replaceAll("[^0-9]", "") : cpf;
        if (cpfLimpo.length() != 11) return false;
        if (cpfLimpo.matches("(\\d)\\1{10}")) return false;
        try {
            int d1 = calcularDigito(cpfLimpo, 10);
            int d2 = calcularDigito(cpfLimpo, 11);
            return d1 == Character.getNumericValue(cpfLimpo.charAt(9))
                && d2 == Character.getNumericValue(cpfLimpo.charAt(10));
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
}
