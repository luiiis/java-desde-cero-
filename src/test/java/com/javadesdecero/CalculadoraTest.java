package com.javadesdecero;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test básico con JUnit 5 - Calculadora con operaciones aritméticas.
 */
class CalculadoraTest {

    // Clase a testear (inner class estática)
    static class Calculadora {
        double sumar(double a, double b) { return a + b; }
        double restar(double a, double b) { return a - b; }
        double multiplicar(double a, double b) { return a * b; }
        double dividir(double a, double b) {
            if (b == 0) throw new ArithmeticException("División por cero");
            return a / b;
        }
        int factorial(int n) {
            if (n < 0) throw new IllegalArgumentException("No se puede calcular factorial de negativo");
            if (n <= 1) return 1;
            return n * factorial(n - 1);
        }
    }

    private final Calculadora calc = new Calculadora();

    @Test
    @DisplayName("Suma de dos números")
    void testSumar() {
        assertEquals(5.0, calc.sumar(2, 3));
        assertEquals(0.0, calc.sumar(-1, 1));
        assertEquals(-5.0, calc.sumar(-2, -3));
    }

    @Test
    @DisplayName("Resta de dos números")
    void testRestar() {
        assertEquals(1.0, calc.restar(3, 2));
        assertEquals(-2.0, calc.restar(-1, 1));
    }

    @Test
    @DisplayName("Multiplicación")
    void testMultiplicar() {
        assertEquals(6.0, calc.multiplicar(2, 3));
        assertEquals(0.0, calc.multiplicar(5, 0));
        assertEquals(6.0, calc.multiplicar(-2, -3));
    }

    @Test
    @DisplayName("División normal")
    void testDividir() {
        assertEquals(2.0, calc.dividir(6, 3));
        assertEquals(2.5, calc.dividir(5, 2));
    }

    @Test
    @DisplayName("División por cero lanza excepción")
    void testDividirPorCero() {
        var ex = assertThrows(ArithmeticException.class, () -> calc.dividir(10, 0));
        assertTrue(ex.getMessage().contains("División por cero"));
    }

    @Test
    @DisplayName("Factorial de números positivos")
    void testFactorial() {
        assertEquals(1, calc.factorial(0));
        assertEquals(1, calc.factorial(1));
        assertEquals(120, calc.factorial(5));
        assertEquals(720, calc.factorial(6));
    }

    @Test
    @DisplayName("Factorial de negativo lanza excepción")
    void testFactorialNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
    }
}
