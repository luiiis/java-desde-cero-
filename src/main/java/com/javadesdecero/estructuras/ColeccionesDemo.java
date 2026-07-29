package com.javadesdecero.estructuras;

import java.util.*;

/**
 * Colecciones: ArrayList, HashMap, HashSet, ordenamiento con Comparator.
 */
public class ColeccionesDemo {

    record Producto(String nombre, double precio, String categoria) {}

    public static void main(String[] args) {
        // --- ArrayList ---
        var productos = new ArrayList<>(List.of(
                new Producto("Laptop", 1200.0, "Electrónica"),
                new Producto("Mouse", 25.0, "Electrónica"),
                new Producto("Café", 8.50, "Alimentos"),
                new Producto("Teclado", 75.0, "Electrónica"),
                new Producto("Pan", 3.20, "Alimentos")
        ));

        // Ordenar por precio (Comparator)
        productos.sort(Comparator.comparingDouble(Producto::precio));
        System.out.println("=== Productos por precio ===");
        productos.forEach(p -> System.out.printf("  %-10s $%8.2f  [%s]%n",
                p.nombre(), p.precio(), p.categoria()));

        // --- HashMap ---
        var porCategoria = new HashMap<String, List<Producto>>();
        for (var prod : productos) {
            porCategoria.computeIfAbsent(prod.categoria(), k -> new ArrayList<>()).add(prod);
        }
        System.out.println("\n=== Agrupado por categoría ===");
        porCategoria.forEach((cat, lista) ->
                System.out.printf("  %s: %d productos, total $%.2f%n",
                        cat, lista.size(),
                        lista.stream().mapToDouble(Producto::precio).sum()));

        // --- HashSet (eliminar duplicados) ---
        var categorias = new HashSet<String>();
        productos.forEach(p -> categorias.add(p.categoria()));
        System.out.printf("%nCategorías únicas: %s%n", categorias);

        // --- Ordenamiento múltiple ---
        productos.sort(Comparator.comparing(Producto::categoria)
                .thenComparing(Comparator.comparingDouble(Producto::precio).reversed()));
        System.out.println("\n=== Por categoría, luego precio desc ===");
        productos.forEach(p -> System.out.printf("  [%s] %-10s $%.2f%n",
                p.categoria(), p.nombre(), p.precio()));
    }
}
