package com.javadesdecero.io;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Collectors;

/**
 * I/O moderno con java.nio.file: Files.writeString, readString, lines, walk.
 */
public class IODemo {

    public static void main(String[] args) throws IOException {
        System.out.println("=== I/O Moderno (java.nio.file) ===\n");

        // 1. Crear directorio temporal de trabajo
        Path dirTemp = Files.createTempDirectory("java-io-demo-");
        System.out.println("--- Directorio temporal: " + dirTemp);

        // 2. Escribir archivo con Files.writeString()
        Path archivo = dirTemp.resolve("notas.txt");
        String contenido = """
                Línea 1: Hola desde Java 21
                Línea 2: Files.writeString es muy simple
                Línea 3: No necesitas BufferedWriter para texto corto
                Línea 4: Java moderno simplifica el I/O
                Línea 5: Fin del archivo
                """;
        Files.writeString(archivo, contenido);
        System.out.println("\n--- Archivo escrito: " + archivo.getFileName());

        // 3. Leer completo con Files.readString()
        System.out.println("\n--- Lectura completa (readString) ---");
        String leido = Files.readString(archivo);
        System.out.println(leido);

        // 4. Leer como stream con Files.lines()
        System.out.println("--- Lectura con stream (lines) - solo líneas con 'Java' ---");
        try (var lineas = Files.lines(archivo)) {
            lineas.filter(l -> l.contains("Java"))
                    .forEach(l -> System.out.println("  " + l));
        }

        // 5. Crear más archivos para demostrar walk()
        Files.writeString(dirTemp.resolve("config.json"), "{\"version\": 1}");
        Files.createDirectory(dirTemp.resolve("subdir"));
        Files.writeString(dirTemp.resolve("subdir").resolve("datos.csv"), "id,nombre\n1,Java");

        // 6. Listar archivos recursivamente con Files.walk()
        System.out.println("\n--- Files.walk() recursivo ---");
        try (var paths = Files.walk(dirTemp)) {
            paths.forEach(p -> {
                String tipo = Files.isDirectory(p) ? "[DIR] " : "      ";
                System.out.println("  " + tipo + dirTemp.relativize(p));
            });
        }

        // 7. Contar líneas totales de archivos .txt
        System.out.println("\n--- Estadísticas ---");
        try (var paths = Files.walk(dirTemp)) {
            long totalLineas = paths.filter(p -> p.toString().endsWith(".txt"))
                    .mapToLong(p -> {
                        try { return Files.lines(p).count(); }
                        catch (IOException e) { return 0; }
                    }).sum();
            System.out.printf("  Total líneas en archivos .txt: %d%n", totalLineas);
        }

        // 8. Limpiar archivos temporales
        System.out.println("\n--- Limpiando archivos temporales ---");
        try (var paths = Files.walk(dirTemp)) {
            paths.sorted(java.util.Comparator.reverseOrder())
                    .forEach(p -> { try { Files.delete(p); } catch (IOException e) { /* ignorar */ } });
        }
        System.out.println("  Directorio temporal eliminado.");
    }
}
