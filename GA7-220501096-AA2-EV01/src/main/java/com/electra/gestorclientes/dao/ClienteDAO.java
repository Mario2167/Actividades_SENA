package com.electra.gestorclientes.dao;

import com.electra.gestorclientes.config.DatabaseConnection;
import com.electra.gestorclientes.model.Cliente;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones JDBC sobre cliente.
 * Columnas tomadas del módulo original: ID_Cliente, NIT, Razon_Social,
 * Direccion, Estado y Fecha_Modificacion.
 */
public class ClienteDAO {
    public List<Cliente> consultar(String nit, String razonSocial, String direccion)
            throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT ID_Cliente, NIT, Razon_Social, Direccion, Estado, Fecha_Modificacion "
              + "FROM cliente WHERE 1=1");
        List<String> filtros = new ArrayList<>();

        if (nit != null && !nit.isBlank()) {
            sql.append(" AND NIT LIKE ?");
            filtros.add("%" + nit.trim() + "%");
        }
        if (razonSocial != null && !razonSocial.isBlank()) {
            sql.append(" AND Razon_Social LIKE ?");
            filtros.add("%" + razonSocial.trim() + "%");
        }
        if (direccion != null && !direccion.isBlank()) {
            sql.append(" AND Direccion LIKE ?");
            filtros.add("%" + direccion.trim() + "%");
        }
        sql.append(" ORDER BY Razon_Social");

        List<Cliente> clientes = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < filtros.size(); i++) {
                statement.setString(i + 1, filtros.get(i));
            }
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    clientes.add(mapear(resultSet));
                }
            }
        }
        return clientes;
    }

    public int insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente "
                + "(NIT, Razon_Social, Direccion, Estado, Fecha_Modificacion) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            asignar(statement, cliente);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        throw new SQLException("No fue posible recuperar el ID generado.");
    }

    public boolean actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET NIT=?, Razon_Social=?, Direccion=?, "
                + "Estado=?, Fecha_Modificacion=? WHERE ID_Cliente=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            asignar(statement, cliente);
            statement.setInt(6, cliente.getIdCliente());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Eliminación lógica: conserva el registro y lo marca como Inactivo.
     * Esta opción protege la información histórica del proyecto.
     */
    public boolean eliminar(int idCliente) throws SQLException {
        String sql = "UPDATE cliente SET Estado=?, Fecha_Modificacion=? WHERE ID_Cliente=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "Inactivo");
            statement.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            statement.setInt(3, idCliente);
            return statement.executeUpdate() > 0;
        }
    }

    private void asignar(PreparedStatement statement, Cliente cliente) throws SQLException {
        statement.setString(1, cliente.getNit());
        statement.setString(2, cliente.getRazonSocial());
        statement.setString(3, cliente.getDireccion());
        statement.setString(4, cliente.getEstado());
        statement.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(rs.getInt("ID_Cliente"), rs.getString("NIT"),
                rs.getString("Razon_Social"), rs.getString("Direccion"),
                rs.getString("Estado"), rs.getTimestamp("Fecha_Modificacion"));
    }
}
