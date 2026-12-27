package com.electra.gestorclientes.service;

import com.electra.gestorclientes.dao.ClienteDAO;
import com.electra.gestorclientes.model.Cliente;
import java.sql.SQLException;
import java.util.List;

/** Aplica validaciones antes de acceder a los datos. */
public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public List<Cliente> consultar(String nit, String razonSocial, String direccion)
            throws SQLException {
        return clienteDAO.consultar(nit, razonSocial, direccion);
    }

    public int guardar(Cliente cliente) throws SQLException {
        validar(cliente);
        if (cliente.getIdCliente() > 0) {
            if (!clienteDAO.actualizar(cliente)) {
                throw new SQLException("No se encontró el cliente para actualizar.");
            }
            return cliente.getIdCliente();
        }
        return clienteDAO.insertar(cliente);
    }

    public void eliminar(int idCliente) throws SQLException {
        if (idCliente <= 0) throw new IllegalArgumentException("Seleccione un cliente válido.");
        if (!clienteDAO.eliminar(idCliente)) throw new SQLException("No se encontró el cliente.");
    }

    private void validar(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Los datos son obligatorios.");
        if (cliente.getNit() == null || cliente.getNit().isBlank())
            throw new IllegalArgumentException("Ingrese el NIT del cliente.");
        if (cliente.getRazonSocial() == null || cliente.getRazonSocial().isBlank())
            throw new IllegalArgumentException("Ingrese la razón social.");
        if (cliente.getEstado() == null || cliente.getEstado().isBlank())
            throw new IllegalArgumentException("Seleccione el estado del cliente.");
    }
}
