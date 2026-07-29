package com.javadesdecero.moderno;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Java moderno: Records, lambdas, streams, Optional, pattern matching, text blocks.
 */
public class JavaModernoDemo {

    // Record (Java 16+)
    record Persona(String nombre, int edad, String ciudad) {}

    // Sealed interface (Java 17+)
    sealed interface Forma permits Circulo, Rectangulo, Triangulo {}
    record Circulo(double radio) implements Forma {}
    record Rectangulo(double ancho, double alto) implements Forma {}
    record Triangulo(double base, double altura) implements Forma {}

    // Pattern matching para calcular área
    static double calcularArea(Forma forma) {
        return switch (forma) {
            case Circulo c -> Math.PI * c.radio() * c.radio();
            case Rectangulo r -> r.ancho() * r.alto();
            case Triangulo t -> (t.base() * t.altura()) / 2;
        };
    }

    public static void main(String[] args) {
        // --- Records ---
        System.out.println("=== Records ===");
        var personas = List.of(
                new Persona("Ana", 28, "Madrid"),
                new Persona("Luis", 35, "Barcelona"),
                new Persona("María", 22, "Sevilla"),
                new Persona("Carlos", 45, "Madrid"),
                new Persona("Elena", 30, "Barcelona")
        );
        personas.forEach(p -> System.out.printf("  %s%n", p));

        // --- Streams + Lambdas ---
        System.out.println("\n=== Streams ===");
        var promedioPorCiudad = personas.stream()
                .collect(Collectors.groupingBy(Persona::ciudad,
                        Collectors.averagingInt(Persona::edad)));
        promedioPorCiudad.forEach((ciudad, prom) ->
                System.out.printf("  %s → edad promedio: %.1f%n", ciudad, prom));

        var nombresMayores30 = personas.stream()
                .filter(p -> p.edad() > 30)
                .map(Persona::nombre)
                .sorted()
                .toList();
        System.out.printf("  Mayores de 30: %s%n", nombresMayores30);

        // --- Optional ---
        System.out.println("\n=== Optional ===");
        Optional<Persona> encontrada = personas.stream()
                .filter(p -> p.nombre().equals("María"))
                .findFirst();
        encontrada.ifPresentOrElse(
                p -> System.out.printf("  Encontrada: %s en %s%n", p.nombre(), p.ciudad()),
                () -> System.out.println("  No encontrada")
        );
        var noExiste = personas.stream()
                .filter(p -> p.nombre().equals("Pedro"))
                .findFirst()
                .orElse(new Persona("Desconocido", 0, "N/A"));
        System.out.printf("  Buscar Pedro: %s%n", noExiste);

        // --- Pattern Matching + Sealed ---
        System.out.println("\n=== Pattern Matching (sealed) ===");
        var formas = List.of(new Circulo(5), new Rectangulo(3, 4), new Triangulo(6, 3));
        for (var forma : formas) {
            System.out.printf("  %s → área: %.2f%n", forma, calcularArea(forma));
        }

        // --- Text Blocks ---
        var json = """
                {
                    "personas": %d,
                    "ciudades": %s,
                    "generado": "Java 21"
                }
                """.formatted(personas.size(), promedioPorCiudad.keySet());
        System.out.println("\n=== Text Block (JSON) ===");
        System.out.println(json);
    }
}
