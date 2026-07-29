package com.javadesdecero.pooavanzada;

import java.util.List;
import java.util.ArrayList;

/**
 * Generics: clase genérica, método genérico, bounded types.
 */
public class GenericsDemo {

    // Clase genérica
    static class Caja<T> {
        private T contenido;

        Caja(T contenido) {
            this.contenido = contenido;
        }

        public T getContenido() { return contenido; }
        public void setContenido(T contenido) { this.contenido = contenido; }

        @Override
        public String toString() {
            return "Caja[%s]".formatted(contenido);
        }
    }

    // Bounded type: solo acepta Number y subclases
    static class CajaNumericA<T extends Number> extends Caja<T> {
        CajaNumericA(T contenido) {
            super(contenido);
        }

        public double valorDouble() {
            return getContenido().doubleValue();
        }
    }

    // Método genérico
    static <T extends Comparable<T>> T maximo(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) max = b;
        if (c.compareTo(max) > 0) max = c;
        return max;
    }

    // Wildcard: acepta lista de cualquier Number
    static double sumarLista(List<? extends Number> lista) {
        return lista.stream().mapToDouble(Number::doubleValue).sum();
    }

    public static void main(String[] args) {
        // --- Clase genérica ---
        System.out.println("=== Caja Genérica ===");
        var cajaString = new Caja<>("Hola Java");
        var cajaInt = new Caja<>(42);
        var cajaList = new Caja<>(List.of("A", "B", "C"));
        System.out.printf("  %s%n  %s%n  %s%n", cajaString, cajaInt, cajaList);

        // --- Bounded type ---
        System.out.println("\n=== Caja Numérica (Bounded) ===");
        var cajaDouble = new CajaNumericA<>(3.14);
        var cajaEntero = new CajaNumericA<>(100);
        System.out.printf("  Double: %.2f%n  Entero como double: %.2f%n",
                cajaDouble.valorDouble(), cajaEntero.valorDouble());

        // --- Método genérico ---
        System.out.println("\n=== Método Genérico: máximo ===");
        System.out.printf("  max(3, 7, 5) = %d%n", maximo(3, 7, 5));
        System.out.printf("  max(\"alfa\", \"beta\", \"gamma\") = %s%n", maximo("alfa", "beta", "gamma"));

        // --- Wildcard ---
        System.out.println("\n=== Wildcard ===");
        var enteros = List.of(1, 2, 3, 4, 5);
        var decimales = List.of(1.5, 2.5, 3.5);
        System.out.printf("  Suma enteros: %.1f%n", sumarLista(enteros));
        System.out.printf("  Suma decimales: %.1f%n", sumarLista(decimales));
    }
}
