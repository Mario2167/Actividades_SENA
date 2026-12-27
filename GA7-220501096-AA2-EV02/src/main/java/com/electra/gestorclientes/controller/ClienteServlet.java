package com.electra.gestorclientes.controller;

import com.electra.gestorclientes.dao.ClienteDAO;
import com.electra.gestorclientes.model.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/clientes")
public class ClienteServlet extends HttpServlet {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        try {
            if ("nuevo".equals(accion)) {
                request.getRequestDispatcher("/WEB-INF/views/cliente-form.jsp").forward(request, response);
            } else if ("editar".equals(accion)) {
                Cliente cliente = clienteDAO.buscarPorId(Integer.parseInt(request.getParameter("id")));
                if (cliente == null) { response.sendError(HttpServletResponse.SC_NOT_FOUND, "Cliente no encontrado"); return; }
                request.setAttribute("cliente", cliente);
                request.getRequestDispatcher("/WEB-INF/views/cliente-form.jsp").forward(request, response);
            } else {
                request.setAttribute("clientes", clienteDAO.listar(request.getParameter("filtro")));
                request.getRequestDispatcher("/WEB-INF/views/clientes.jsp").forward(request, response);
            }
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("No fue posible consultar la información de clientes.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        try {
            if ("crear".equals(accion) || "actualizar".equals(accion)) {
                String nit = valor(request, "nit");
                String razonSocial = valor(request, "razonSocial");
                String direccion = valor(request, "direccion");
                if (nit.isBlank() || razonSocial.isBlank()) {
                    request.setAttribute("error", "NIT y razón social son obligatorios.");
                    Cliente cliente = construir(request);
                    if ("actualizar".equals(accion)) cliente.setIdCliente(Integer.parseInt(request.getParameter("id")));
                    request.setAttribute("cliente", cliente);
                    request.getRequestDispatcher("/WEB-INF/views/cliente-form.jsp").forward(request, response);
                    return;
                }
                Cliente cliente = construir(request);
                if ("crear".equals(accion)) clienteDAO.crear(cliente);
                else {
                    cliente.setIdCliente(Integer.parseInt(request.getParameter("id")));
                    clienteDAO.actualizar(cliente);
                }
            } else if ("inactivar".equals(accion)) {
                clienteDAO.inactivar(Integer.parseInt(request.getParameter("id")));
            }
            response.sendRedirect(request.getContextPath() + "/clientes");
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("No fue posible guardar el cambio solicitado.", e);
        }
    }

    private Cliente construir(HttpServletRequest request) {
        Cliente c = new Cliente();
        c.setNit(valor(request, "nit"));
        c.setRazonSocial(valor(request, "razonSocial"));
        c.setDireccion(valor(request, "direccion"));
        return c;
    }

    private String valor(HttpServletRequest request, String nombre) {
        String valor = request.getParameter(nombre);
        return valor == null ? "" : valor.trim();
    }
}
