package com.example.calculator.application.service;

import com.example.calculator.application.port.in.CalculateUseCase;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CalculateService implements CalculateUseCase {

    @Override
    public String calculateExpression(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("expression must not be null");
        }

        // Normalize and split by '+'. Permit spaces around tokens.
        // Exemplo válido: "1+2+4" ou " 1 + 2 +4 "
        String[] tokens = expression.split("\\+");

        if (tokens.length == 0) {
            throw new IllegalArgumentException("expression must contain at least one number");
        }

        BigDecimal sum = BigDecimal.ZERO;
        int validCount = 0;

        for (String rawToken : tokens) {
            String token = rawToken == null ? "" : rawToken.trim();
            if (token.isEmpty()) {
                // Se houver algo como "1++2" ou "+1+2" consideramos inválido
                throw new IllegalArgumentException("invalid token in expression: empty operand");
            }
            try {
                BigDecimal value = new BigDecimal(token);
                sum = sum.add(value);
                validCount++;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("invalid number: '" + token + "'");
            }
        }

        if (validCount == 0) {
            throw new IllegalArgumentException("expression must contain at least one valid number");
        }

        return sum.stripTrailingZeros().toPlainString();
    }
}