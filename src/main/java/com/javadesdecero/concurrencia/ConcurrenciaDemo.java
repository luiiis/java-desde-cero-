package com.javadesdecero.concurrencia;

import java.util.concurrent.*;
import java.util.stream.IntStream;

/**
 * Concurrencia en Java 21: threads, ExecutorService, CompletableFuture y Virtual Threads.
 */
public class ConcurrenciaDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== Concurrencia en Java 21 ===\n");

        // 1. Thread con Runnable/lambda
        System.out.println("--- Threads clásicos ---");
        Thread hilo = Thread.ofPlatform().name("mi-hilo").start(() ->
                System.out.printf("  [%s] Hola desde un thread%n", Thread.currentThread().getName()));
        hilo.join();

        // 2. ExecutorService con pool fijo
        System.out.println("\n--- ExecutorService (pool de 3) ---");
        try (var executor = Executors.newFixedThreadPool(3)) {
            var futures = IntStream.rangeClosed(1, 5)
                    .mapToObj(i -> executor.submit(() -> {
                        Thread.sleep(100);
                        return "Tarea-%d completada por %s".formatted(i, Thread.currentThread().getName());
                    }))
                    .toList();
            for (var f : futures) System.out.println("  " + f.get());
        }

        // 3. CompletableFuture: supplyAsync + thenApply + thenCombine
        System.out.println("\n--- CompletableFuture ---");
        var precio = CompletableFuture.supplyAsync(() -> {
            sleep(200);
            return 100.0;
        });
        var descuento = CompletableFuture.supplyAsync(() -> {
            sleep(150);
            return 0.15;
        });
        var total = precio.thenCombine(descuento, (p, d) -> p * (1 - d))
                .thenApply(v -> "Precio final: $%.2f".formatted(v));
        System.out.println("  " + total.get());

        // 4. Virtual Threads (Java 21)
        System.out.println("\n--- Virtual Threads ---");
        long inicio = System.currentTimeMillis();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var tareas = IntStream.rangeClosed(1, 10_000)
                    .mapToObj(i -> executor.submit(() -> {
                        Thread.sleep(100);
                        return i;
                    }))
                    .toList();
            int suma = 0;
            for (var t : tareas) suma += t.get();
            System.out.printf("  Suma de 10,000 tareas: %,d%n", suma);
        }
        long duracion = System.currentTimeMillis() - inicio;
        System.out.printf("  Tiempo con virtual threads: %d ms (paralelo, no 10,000 × 100ms)%n", duracion);

        // 5. Comparación: secuencial vs paralelo
        System.out.println("\n--- Secuencial vs Paralelo ---");
        long t1 = System.currentTimeMillis();
        for (int i = 0; i < 5; i++) sleep(100);
        System.out.printf("  Secuencial (5×100ms): %d ms%n", System.currentTimeMillis() - t1);

        long t2 = System.currentTimeMillis();
        try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
            var fs = IntStream.range(0, 5).mapToObj(i -> exec.submit(() -> sleep(100))).toList();
            for (var f : fs) f.get();
        }
        System.out.printf("  Paralelo   (5×100ms): %d ms%n", System.currentTimeMillis() - t2);
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
