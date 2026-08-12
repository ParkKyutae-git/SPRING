package com.global.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.global.test.service.CalculatorService;

class CalculatorServiceTest {

    private CalculatorService calculatorService;

    @BeforeEach
    void setUp() {
        calculatorService = new CalculatorService();
    }

    @Test
    @DisplayName("두 수를 더하면 정확한 합을 반환한다")
    void addTest() {
        int result = calculatorService.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    @DisplayName("0으로 나누면 예외가 발생한다")
    void divideByZeroTest() {
        assertThrows(IllegalArgumentException.class,
                () -> calculatorService.divide(10, 0));
    }
}