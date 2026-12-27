package com.electra.gestorclientes.dao;

import com.electra.gestorclientes.config.DatabaseConnection;
import com.electra.gestorclientes.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    public List<Cliente> listar(String filtro) throws SQLException {
        String sql = "SELECT ID_Cliente, NIT, Razon_Social, Direccion, Estado, Fecha_Modificacion " +
                     "FROM cliente WHERE NIT LIKE ? OR Razon_Social LIKE ? OR Direccion LIKE ? ORDER BY Razon_Social";
        List<Cliente> clientes = new ArrayList<>();
        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            String criterio = "%" + (filtro == null ? "" : filtro.trim()) + "%";
            ps.setString(1, criterio); ps.setString(2, criterio); ps.setString(3, criterio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) clientes.add(mapear(rs));
            }
        }
        return clientes;
    }

    public Cliente buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID_Cliente, NIT, Razon_Social, Direccion, Estado, Fecha_Modificacion FROM cliente WHERE ID_Cliente = ?";
        try (Connection cn = DatabaseConnection.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        }
    }

    public void crear(Cliente c) throws SQLException {
        String sql = "INSERT INTO cliente (NIT, Razon_Social, Direccion, Estado, Fecha_Modificacion) VALUES (?, ?, ?, 'Activo', CURRENT_TIMESTAMP)";
        try (Connection cn = DatabaseConnection.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNit()); ps.setString(2, c.getRazonSocial()); ps.setString(3, c.getDireccion());
            ps.executeUpdate();
        }
    }

    public void actualizar(Cliente c) throws SQLException {
        String sql = "UPDATE cliente SET NIT=?, Razon_Social=?, Direccion=?, Fecha_Modificacion=CURRENT_TIMESTAMP WHERE ID_Cliente=?";
        try (Connection cn = DatabaseConnection.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNit()); ps.setString(2, c.getRazonSocial()); ps.setString(3, c.getDireccion());
            ps.setInt(4, c.getIdCliente()); ps.executeUpdate();
        }
    }

    public void inactivar(int id) throws SQLException {
        String sql = "UPDATE cliente SET Estado='Inactivo', Fecha_Modificacion=CURRENT_TIMESTAMP WHERE ID_Cliente=?";
        try (Connection cn = DatabaseConnection.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setIdCliente(rs.getInt("ID_Cliente")); c.setNit(rs.getString("NIT"));
        c.setRazonSocial(rs.getString("Razon_Social")); c.setDireccion(rs.getString("Direccion"));
        c.setEstado(rs.getString("Estado")); c.setFechaModificacion(rs.getTimestamp("Fecha_Modificacion"));
        return c;
    }
}
