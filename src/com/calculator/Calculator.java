package com.calculator;

import com.calculator.operations.Operation;
import com.calculator.operations.Addition;
import com.calculator.operations.Subtraction;
import com.calculator.operations.Multiplication;
import com.calculator.operations.Division;

import java.util.HashMap;
import java.util.Map;

public class Calculator {
    private Map<String, Operation> operations;
    private double currentResult;
    private String lastOperation;
    
    public Calculator() {
        operations = new HashMap<>();
        initializeOperations();
        currentResult = 0;
        lastOperation = "";
    }
    
    private void initializeOperations() {
        operations.put("+", new Addition());
        operations.put("-", new Subtraction());
        operations.put("*", new Multiplication());
        operations.put("/", new Division());
    }
    
    public double calculate(double a, double b, String operation) {
        Operation op = operations.get(operation);
        if (op == null) {
            throw new IllegalArgumentException("Invalid operation: " + operation);
        }
        currentResult = op.calculate(a, b);
        lastOperation = operation;
        return currentResult;
    }
    
    public double calculate(double b, String operation) {
        return calculate(currentResult, b, operation);
    }
    
    public double getCurrentResult() {
        return currentResult;
    }
    
    public void clear() {
        currentResult = 0;
        lastOperation = "";
    }
    
    public boolean isValidOperation(String operation) {
        return operations.containsKey(operation);
    }
    
    public String getOperationSymbol(String operation) {
        Operation op = operations.get(operation);
        return op != null ? op.getOperationSymbol() : "";
    }
}