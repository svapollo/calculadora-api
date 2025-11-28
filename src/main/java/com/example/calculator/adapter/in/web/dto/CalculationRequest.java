package com.example.calculator.adapter.in.web.dto;

public class CalculationRequest {
    private String expression;
    private String operation;

    public CalculationRequest() {}

    public CalculationRequest(String expression) {
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }
}