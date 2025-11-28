package com.example.calculator.application.port.in;

public interface CalculateUseCase {
    /**
     * Recebe uma expressão de soma com N operandos (ex: "1+2+4") e retorna o resultado como String.
     * Deve usar BigDecimal internamente para evitar problemas de precisão.
     */
    String calculateExpression(String expression);
}