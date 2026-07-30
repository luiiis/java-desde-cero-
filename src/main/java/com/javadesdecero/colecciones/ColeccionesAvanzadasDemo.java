package com.javadesdecero.colecciones;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Colecciones avanzadas: Streams complejos, Comparator, colecciones inmutables y Collectors.
 */
public class ColeccionesAvanzadasDemo {

    record Producto(String nombre, String categoria, double precio, int stock) {}

    public static void main(String[] args) {
        System.out.println("=== Colecciones Avanzadas ===\n");

        var productos = List.of(
                new Producto("Laptop", "Electrónica", 1200.0, 5),
                new Producto("Mouse", "Electrónica", 25.0, 100),
                new Producto("Teclado", "Electrónica", 75.0, 50),
                new Producto("Silla", "Oficina", 350.0, 20),
                new Producto("Escritorio", "Oficina", 500.0, 10),
                new Producto("Café", "Alimentos", 8.0, 200),
                new Producto("Galletas", "Alimentos", 3.5, 150)
        );

        // 1. groupingBy: agrupar por categoría
        System.out.println("--- Agrupados por categoría ---");
        var porCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::categoria));
        porCategoria.forEach((cat, lista) ->
                System.out.printf("  %s: %s%n", cat, lista.stream().map(Producto::nombre).collect(Collectors.joining(", "))));

        // 2. partitioningBy: precio > $100
        System.out.println("\n--- Partición: precio > $100 ---");
        var particion = productos.stream()
                .collect(Collectors.partitioningBy(p -> p.precio() > 100));
        System.out.printf("  Caros: %d | Baratos: %d%n", particion.get(true).size(), particion.get(false).size());

        // 3. summarizingInt: estadísticas de stock
        System.out.println("\n--- Estadísticas de stock ---");
        var stats = productos.stream().collect(Collectors.summarizingInt(Producto::stock));
        System.out.printf("  Total: %d | Promedio: %.1f | Máx: %d | Mín: %d%n",
                stats.getSum(), stats.getAverage(), stats.getMax(), stats.getMin());

        // 4. Comparator.comparing().thenComparing().reversed()
        System.out.println("\n--- Ordenados: categoría ASC, precio DESC ---");
        productos.stream()
                .sorted(Comparator.comparing(Producto::categoria)
                        .thenComparing(Comparator.comparingDouble(Producto::precio).reversed()))
                .forEach(p -> System.out.printf("  %-12s | %-12s | $%,.2f%n", p.nombre(), p.categoria(), p.precio()));

        // 5. Collectors.toMap: nombre -> precio
        System.out.println("\n--- Map nombre -> precio ---");
        var mapa = productos.stream()
                .collect(Collectors.toMap(Producto::nombre, Producto::precio));
        System.out.println("  " + mapa);

        // 6. Map.of() inmutable
        System.out.println("\n--- Map inmutable ---");
        var config = Map.of("timeout", 30, "retries", 3, "port", 8080);
        System.out.println("  " + config);
        // config.put("nuevo", 1); // UnsupportedOperationException
    }
}
