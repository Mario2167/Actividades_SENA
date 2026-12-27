package com.electra.gestorclientes.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/gestion_clientes?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MySQL en WEB-INF/lib.", e);
        }
        String url = valueOrDefault("DB_URL", DEFAULT_URL);
        String user = valueOrDefault("DB_USER", "root");
        String password = valueOrDefault("DB_PASSWORD", "Marito2167");
        return DriverManager.getConnection(url, user, password);
    }

    private static String valueOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
