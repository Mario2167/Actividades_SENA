package com.electra.gestorclientes.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Administra conexiones JDBC con MySQL. */
public final class DatabaseConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/gestion_clientes?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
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
