package com.javadesdecero.controlflujo;

/**
 * Estructuras de control: if/else, switch expression, for, while.
 */
public class ControlFlujo {

    public static void main(String[] args) {
        // --- IF / ELSE ---
        var nota = 85;
        String calificacion;
        if (nota >= 90) {
            calificacion = "Sobresaliente";
        } else if (nota >= 80) {
            calificacion = "Notable";
        } else if (nota >= 60) {
            calificacion = "Aprobado";
        } else {
            calificacion = "Reprobado";
        }
        System.out.printf("Nota %d → %s%n", nota, calificacion);

        // --- SWITCH EXPRESSION (Java 14+) ---
        var dia = 3;
        var tipoDia = switch (dia) {
            case 1, 2, 3, 4, 5 -> "Laboral";
            case 6, 7 -> "Fin de semana";
            default -> "Día inválido";
        };
        System.out.printf("Día %d → %s%n", dia, tipoDia);

        // Switch con bloques y yield
        var mes = 2;
        var diasMes = switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                var anio = 2024;
                yield (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0) ? 29 : 28;
            }
            default -> throw new IllegalArgumentException("Mes inválido: " + mes);
        };
        System.out.printf("Mes %d tiene %d días%n", mes, diasMes);

        // --- FOR clásico ---
        System.out.print("Fibonacci: ");
        int a = 0, b = 1;
        for (int i = 0; i < 10; i++) {
            System.out.print(a + " ");
            var temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();

        // --- WHILE con break ---
        var suma = 0;
        var n = 1;
        while (true) {
            suma += n;
            if (suma > 100) break;
            n++;
        }
        System.out.printf("Suma 1..%d supera 100 → suma = %d%n", n, suma);

        // --- FOR-EACH ---
        var frutas = new String[]{"Manzana", "Banana", "Cereza", "Durazno"};
        System.out.print("Frutas con más de 5 letras: ");
        for (var fruta : frutas) {
            if (fruta.length() > 5) {
                System.out.print(fruta + " ");
            }
        }
        System.out.println();
    }
}
