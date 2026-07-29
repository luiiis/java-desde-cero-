package com.javadesdecero.strings;

import java.util.regex.Pattern;

/**
 * Strings: StringBuilder, métodos de String, regex básico.
 */
public class StringsDemo {

    public static void main(String[] args) {
        // --- Métodos de String ---
        System.out.println("=== Métodos de String ===");
        var texto = "  Hola Mundo Java 21  ";
        System.out.printf("  Original:    '%s'%n", texto);
        System.out.printf("  strip():     '%s'%n", texto.strip());
        System.out.printf("  uppercase:   '%s'%n", texto.strip().toUpperCase());
        System.out.printf("  replace:     '%s'%n", texto.strip().replace("Mundo", "World"));
        System.out.printf("  contains:    %b%n", texto.contains("Java"));
        System.out.printf("  startsWith:  %b%n", texto.strip().startsWith("Hola"));
        System.out.printf("  substring:   '%s'%n", texto.strip().substring(5, 10));

        // split
        var csv = "Java,Python,C++,JavaScript,Go";
        var lenguajes = csv.split(",");
        System.out.printf("  split(\",\"):  %d elementos%n", lenguajes.length);

        // --- StringBuilder ---
        System.out.println("\n=== StringBuilder ===");
        var sb = new StringBuilder();
        sb.append("SELECT * FROM usuarios");
        sb.append(" WHERE activo = true");
        sb.append(" ORDER BY nombre");
        sb.append(" LIMIT 10;");
        System.out.printf("  Query: %s%n", sb);
        System.out.printf("  Length: %d%n", sb.length());

        // Construir tabla
        var tabla = new StringBuilder();
        tabla.append("┌──────────┬──────┐\n");
        tabla.append("│ Lenguaje │ Año  │\n");
        tabla.append("├──────────┼──────┤\n");
        for (var entry : new String[][]{{"Java", "1995"}, {"Python", "1991"}, {"Go", "2009"}}) {
            tabla.append("│ %-8s │ %s │\n".formatted(entry[0], entry[1]));
        }
        tabla.append("└──────────┴──────┘");
        System.out.println(tabla);

        // --- Regex ---
        System.out.println("\n=== Regex ===");
        var email = "usuario@dominio.com";
        var emailPattern = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
        System.out.printf("  '%s' es email válido: %b%n", email, emailPattern.matcher(email).matches());

        // Extraer números de un texto
        var textoConNumeros = "Tengo 3 gatos, 2 perros y 15 peces";
        var numPattern = Pattern.compile("\\d+");
        var matcher = numPattern.matcher(textoConNumeros);
        System.out.printf("  Texto: '%s'%n  Números encontrados: ", textoConNumeros);
        while (matcher.find()) {
            System.out.print(matcher.group() + " ");
        }
        System.out.println();

        // Reemplazar con regex
        var telefono = "Mi número es 555-123-4567 y otro es 555-987-6543";
        var censurado = telefono.replaceAll("\\d{3}-\\d{3}-\\d{4}", "[CENSURADO]");
        System.out.printf("  Original:  %s%n  Censurado: %s%n", telefono, censurado);
    }
}
