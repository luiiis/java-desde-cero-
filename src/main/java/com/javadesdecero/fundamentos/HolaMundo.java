package com.javadesdecero.fundamentos;

import java.util.Scanner;

/**
 * Primer programa: variables, tipos primitivos, printf y Scanner.
 */
public class HolaMundo {

    public static void main(String[] args) {
        // Tipos primitivos
        int edad = 28;
        double salario = 45_000.50;
        boolean activo = true;
        char inicial = 'L';
        String nombre = "Carlos";

        // var (inferencia de tipo - Java 10+)
        var lenguaje = "Java 21";
        var version = 21;

        // Salida con printf
        System.out.printf("=== Hola Mundo desde %s ===%n", lenguaje);
        System.out.printf("Nombre: %s | Inicial: %c%n", nombre, inicial);
        System.out.printf("Edad: %d | Salario: $%,.2f%n", edad, salario);
        System.out.printf("Activo: %b | Versión: %d%n", activo, version);

        // Constantes
        final double PI = 3.14159;
        System.out.printf("PI = %.5f%n", PI);

        // Operaciones básicas
        var area = PI * 5 * 5;
        System.out.printf("Área círculo (r=5): %.2f%n", area);

        // Text block (Java 15+)
        var resumen = """
                ╔══════════════════════════╗
                ║  Tipos primitivos Java:  ║
                ║  byte, short, int, long  ║
                ║  float, double           ║
                ║  char, boolean           ║
                ╚══════════════════════════╝
                """;
        System.out.println(resumen);

        // Scanner - entrada del usuario
        var scanner = new Scanner(System.in);
        System.out.print("¿Cuál es tu nombre? ");
        var input = scanner.nextLine();
        System.out.printf("¡Hola, %s! Bienvenido a Java %d.%n", input, version);
        scanner.close();
    }
}
