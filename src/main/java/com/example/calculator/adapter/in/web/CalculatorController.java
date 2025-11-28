package com.example.calculator.adapter.in.web;

import com.example.calculator.application.port.in.CalculateUseCase;
import com.example.calculator.adapter.in.web.dto.CalculationRequest;
import com.example.calculator.adapter.in.web.dto.CalculationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calc")
public class CalculatorController {

    private final CalculateUseCase calculateUseCase;

    public CalculatorController(CalculateUseCase calculateUseCase) {
        this.calculateUseCase = calculateUseCase;
    }

    @PostMapping
    public ResponseEntity<CalculationResponse> calculate(@RequestBody CalculationRequest request) {
        if (request == null || request.getExpression() == null) {
            return ResponseEntity.badRequest().body(new CalculationResponse("error: expression must be provided"));
        }
        try {
            String result = calculateUseCase.calculateExpression(request.getExpression());
            return ResponseEntity.ok(new CalculationResponse(result));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(new CalculationResponse("error: " + ex.getMessage()));
        }
    }
}