package com.javadesdecero.patrones;

import java.util.List;

/**
 * Patrones de diseño: Singleton (enum), Strategy con lambdas, Builder simplificado.
 */
public class PatronesDemo {

    // --- SINGLETON con Enum ---
    enum Configuracion {
        INSTANCIA;

        private String dbUrl = "jdbc:h2:mem:default";
        private int maxConexiones = 10;

        public String getDbUrl() { return dbUrl; }
        public int getMaxConexiones() { return maxConexiones; }
        public void setDbUrl(String url) { this.dbUrl = url; }
    }

    // --- STRATEGY con Lambdas ---
    @FunctionalInterface
    interface EstrategiaPrecio {
        double calcular(double precioBase);
    }

    static final EstrategiaPrecio PRECIO_NORMAL = precio -> precio;
    static final EstrategiaPrecio DESCUENTO_10 = precio -> precio * 0.90;
    static final EstrategiaPrecio DESCUENTO_VIP = precio -> precio * 0.75;
    static final EstrategiaPrecio BLACK_FRIDAY = precio -> precio * 0.50;

    // --- BUILDER ---
    record HttpRequest(String method, String url, String body,
                       List<String> headers, int timeout) {

        static Builder builder(String url) { return new Builder(url); }

        static class Builder {
            private String method = "GET";
            private final String url;
            private String body = "";
            private List<String> headers = List.of();
            private int timeout = 30;

            Builder(String url) { this.url = url; }
            Builder method(String m) { this.method = m; return this; }
            Builder body(String b) { this.body = b; return this; }
            Builder headers(String... h) { this.headers = List.of(h); return this; }
            Builder timeout(int t) { this.timeout = t; return this; }

            HttpRequest build() {
                return new HttpRequest(method, url, body, headers, timeout);
            }
        }
    }

    public static void main(String[] args) {
        // --- Singleton ---
        System.out.println("=== Singleton (Enum) ===");
        var config = Configuracion.INSTANCIA;
        System.out.printf("  DB: %s%n", config.getDbUrl());
        System.out.printf("  Max conexiones: %d%n", config.getMaxConexiones());
        config.setDbUrl("jdbc:h2:mem:produccion");
        System.out.printf("  DB actualizada: %s%n", Configuracion.INSTANCIA.getDbUrl());

        // --- Strategy ---
        System.out.println("\n=== Strategy (Lambdas) ===");
        var precioBase = 100.0;
        var estrategias = List.of(
                new Object[]{"Normal", PRECIO_NORMAL},
                new Object[]{"Descuento 10%", DESCUENTO_10},
                new Object[]{"VIP", DESCUENTO_VIP},
                new Object[]{"Black Friday", BLACK_FRIDAY}
        );
        for (var entry : estrategias) {
            var nombre = (String) entry[0];
            var estrategia = (EstrategiaPrecio) entry[1];
            System.out.printf("  %-15s → $%.2f%n", nombre, estrategia.calcular(precioBase));
        }

        // --- Builder ---
        System.out.println("\n=== Builder ===");
        var request = HttpRequest.builder("https://api.example.com/users")
                .method("POST")
                .body("{\"nombre\": \"Ana\"}")
                .headers("Content-Type: application/json", "Authorization: Bearer token123")
                .timeout(60)
                .build();
        System.out.printf("  %s %s%n", request.method(), request.url());
        System.out.printf("  Body: %s%n", request.body());
        System.out.printf("  Headers: %s%n", request.headers());
        System.out.printf("  Timeout: %ds%n", request.timeout());
    }
}
