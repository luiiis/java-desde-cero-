package com.javadesdecero.database;

import java.sql.*;

/**
 * JDBC con H2 in-memory: conexión, DDL, INSERT con PreparedStatement, SELECT con ResultSet.
 */
public class DatabaseDemo {

    public static void main(String[] args) throws SQLException {
        System.out.println("=== JDBC con H2 In-Memory ===\n");

        // 1. Conexión a base de datos en memoria
        String url = "jdbc:h2:mem:demo;DB_CLOSE_DELAY=-1";
        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            System.out.println("--- Conexión establecida: " + conn.getMetaData().getDatabaseProductName());

            // 2. Crear tabla
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("""
                    CREATE TABLE productos (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        precio DECIMAL(10,2) NOT NULL,
                        stock INT DEFAULT 0
                    )
                """);
                System.out.println("--- Tabla 'productos' creada");
            }

            // 3. INSERT con PreparedStatement (previene SQL injection)
            String insertSQL = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                var datos = new Object[][]{
                        {"Laptop", 1200.00, 5},
                        {"Mouse", 25.50, 100},
                        {"Teclado", 75.00, 50},
                        {"Monitor", 450.00, 15},
                        {"Auriculares", 89.99, 30}
                };
                for (var fila : datos) {
                    ps.setString(1, (String) fila[0]);
                    ps.setDouble(2, (double) fila[1]);
                    ps.setInt(3, (int) fila[2]);
                    ps.addBatch();
                }
                int[] resultados = ps.executeBatch();
                System.out.printf("--- %d registros insertados%n%n", resultados.length);
            }

            // 4. SELECT con ResultSet
            System.out.println("--- Todos los productos ---");
            System.out.printf("  %-4s %-15s %10s %6s%n", "ID", "Nombre", "Precio", "Stock");
            System.out.println("  " + "-".repeat(40));
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM productos ORDER BY precio DESC")) {
                while (rs.next()) {
                    System.out.printf("  %-4d %-15s $%,9.2f %6d%n",
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"));
                }
            }

            // 5. Consulta con filtro
            System.out.println("\n--- Productos con precio > $50 ---");
            String query = "SELECT nombre, precio FROM productos WHERE precio > ? ORDER BY nombre";
            try (PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setDouble(1, 50.0);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.printf("  %s: $%.2f%n", rs.getString("nombre"), rs.getDouble("precio"));
                    }
                }
            }

            // 6. Aggregate
            System.out.println("\n--- Estadísticas ---");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total, AVG(precio) as promedio, SUM(stock) as stock_total FROM productos")) {
                if (rs.next()) {
                    System.out.printf("  Productos: %d | Precio promedio: $%.2f | Stock total: %d%n",
                            rs.getInt("total"), rs.getDouble("promedio"), rs.getInt("stock_total"));
                }
            }
        }
        System.out.println("\n--- Conexión cerrada (H2 in-memory se destruye) ---");
    }
}
