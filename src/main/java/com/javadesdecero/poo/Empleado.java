package com.javadesdecero.poo;

/**
 * POO: encapsulamiento, constructor, toString, herencia.
 */
public class Empleado {

    private String nombre;
    private double salario;
    private int edad;

    public Empleado(String nombre, double salario, int edad) {
        this.nombre = nombre;
        this.salario = salario;
        this.edad = edad;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public double getSalario() { return salario; }
    public int getEdad() { return edad; }
    public void setSalario(double salario) { this.salario = salario; }

    public double calcularBonus() {
        return salario * 0.10;
    }

    @Override
    public String toString() {
        return "%s (edad=%d, salario=$%,.2f)".formatted(nombre, edad, salario);
    }

    // --- Clase interna: Gerente hereda de Empleado ---
    static class Gerente extends Empleado {
        private final String departamento;
        private final int empleadosACargo;

        Gerente(String nombre, double salario, int edad, String departamento, int empleadosACargo) {
            super(nombre, salario, edad);
            this.departamento = departamento;
            this.empleadosACargo = empleadosACargo;
        }

        @Override
        public double calcularBonus() {
            return getSalario() * 0.20 + (empleadosACargo * 500);
        }

        @Override
        public String toString() {
            return "%s [Gerente %s, %d personas]".formatted(
                    super.toString(), departamento, empleadosACargo);
        }
    }

    // --- Main ---
    public static void main(String[] args) {
        var emp1 = new Empleado("Ana García", 35000, 30);
        var emp2 = new Empleado("Luis Pérez", 42000, 35);
        var gerente = new Gerente("María López", 60000, 45, "TI", 8);

        System.out.println("=== Empleados ===");
        for (var emp : new Empleado[]{emp1, emp2, gerente}) {
            System.out.printf("  %s → Bonus: $%,.2f%n", emp, emp.calcularBonus());
        }

        // Polimorfismo en acción
        emp1.setSalario(38000);
        System.out.printf("%nDespués del aumento: %s%n", emp1);
    }
}
