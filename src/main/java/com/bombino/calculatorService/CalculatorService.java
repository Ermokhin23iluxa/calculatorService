package com.bombino.calculatorService;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculatorService {

    public int add(int left, int right) {
        return left + right;
    }

    public int subtract(int left, int right) {
        return left - right;
    }

    public int multiply(int left, int right) {
        return left * right;
    }

    public BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        if (dividend == null || divisor == null) {
            throw new IllegalArgumentException("Arguments must not be null");
        }
        if (BigDecimal.ZERO.compareTo(divisor) == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return dividend.divide(divisor, 2, RoundingMode.HALF_UP);
    }

    public boolean isEven(int value) {
        return value % 2 == 0;
    }

    public int max(int first, int second, int third) {
        return Math.max(first, Math.max(second, third));
    }

    public String describeNumber(int value) {
        if (value > 0) {
            return "positive";
        }
        if (value < 0) {
            return "negative";
        }
        return "zero";
    }
}
