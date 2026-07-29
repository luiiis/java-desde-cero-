package com.javadesdecero.excepciones;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Excepciones: try-catch, excepción personalizada, try-with-resources.
 */
public class ManejoErrores {

    // Excepción personalizada
    static class EdadInvalidaException extends Exception {
        private final int edad;

        EdadInvalidaException(int edad) {
            super("Edad inválida: %d. Debe estar entre 0 y 150.".formatted(edad));
            this.edad = edad;
        }

        public int getEdad() { return edad; }
    }

    static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 150) {
            throw new EdadInvalidaException(edad);
        }
        System.out.printf("  Edad %d es válida ✓%n", edad);
    }

    public static void main(String[] args) {
        // --- Try-catch básico ---
        System.out.println("=== Try-Catch Básico ===");
        try {
            var resultado = 10 / 0;
            System.out.println(resultado);
        } catch (ArithmeticException e) {
            System.out.printf("  Error aritmético: %s%n", e.getMessage());
        }

        // --- Múltiples catch ---
        System.out.println("\n=== Múltiples Catch ===");
        try {
            var numeros = new int[]{1, 2, 3};
            System.out.println(numeros[10]);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.printf("  Error capturado: %s%n", e.getClass().getSimpleName());
        }

        // --- Excepción personalizada ---
        System.out.println("\n=== Excepción Personalizada ===");
        for (var edad : new int[]{25, -5, 200, 80}) {
            try {
                validarEdad(edad);
            } catch (EdadInvalidaException e) {
                System.out.printf("  ✗ %s%n", e.getMessage());
            }
        }

        // --- Try-with-resources ---
        System.out.println("\n=== Try-With-Resources ===");
        var tempFile = Path.of(System.getProperty("java.io.tmpdir"), "demo_java.txt");
        try (var writer = Files.newBufferedWriter(tempFile)) {
            writer.write("Línea 1: Hola desde Java 21\n");
            writer.write("Línea 2: Try-with-resources cierra el recurso automáticamente\n");
            System.out.printf("  Archivo escrito: %s%n", tempFile);
        } catch (IOException e) {
            System.out.printf("  Error de escritura: %s%n", e.getMessage());
        }

        try (var reader = Files.newBufferedReader(tempFile)) {
            reader.lines().forEach(line -> System.out.printf("  > %s%n", line));
        } catch (IOException e) {
            System.out.printf("  Error de lectura: %s%n", e.getMessage());
        } finally {
            try { Files.deleteIfExists(tempFile); } catch (IOException ignored) {}
        }
    }
}
