package com.electra.gestorclientes.view;

import com.electra.gestorclientes.model.Cliente;
import com.electra.gestorclientes.service.ClienteService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class ClientePanel extends JPanel {
    private final ClienteService service = new ClienteService();
    private final JTextField filtroNit = new JTextField(9);
    private final JTextField filtroRazon = new JTextField(13);
    private final JTextField filtroDireccion = new JTextField(11);
    private final JLabel cantidad = new JLabel("Clientes encontrados: 0");
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "NIT", "Razón social", "Dirección", "Estado"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable tabla = new JTable(modelo);

    public ClientePanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(crearFiltros(), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(crearAcciones(), BorderLayout.SOUTH);
        cargarClientes();
    }

    private JPanel crearFiltros() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Consulta de clientes"));
        panel.add(new JLabel("NIT:")); panel.add(filtroNit);
        panel.add(new JLabel("Razón social:")); panel.add(filtroRazon);
        panel.add(new JLabel("Dirección:")); panel.add(filtroDireccion);
        JButton buscar = new JButton("Buscar");
        buscar.addActionListener(e -> cargarClientes());
        panel.add(buscar);
        JButton limpiar = new JButton("Limpiar");
        limpiar.addActionListener(e -> {
            filtroNit.setText(""); filtroRazon.setText(""); filtroDireccion.setText("");
            cargarClientes();
        });
        panel.add(limpiar);
        return panel;
    }

    private JPanel crearAcciones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton nuevo = new JButton("Nuevo cliente");
        nuevo.addActionListener(e -> abrirFormulario(null));
        JButton editar = new JButton("Editar");
        editar.addActionListener(e -> {
            Cliente seleccionado = seleccionado();
            if (seleccionado != null) abrirFormulario(seleccionado);
        });
        JButton eliminar = new JButton("Inactivar");
        eliminar.addActionListener(e -> eliminarSeleccionado());
        panel.add(cantidad); panel.add(nuevo); panel.add(editar); panel.add(eliminar);
        return panel;
    }

    private void cargarClientes() {
        try {
            List<Cliente> clientes = service.consultar(
                    filtroNit.getText(), filtroRazon.getText(), filtroDireccion.getText());
            modelo.setRowCount(0);
            for (Cliente c : clientes) {
                modelo.addRow(new Object[]{c.getIdCliente(), c.getNit(),
                        c.getRazonSocial(), c.getDireccion(), c.getEstado()});
            }
            cantidad.setText("Clientes encontrados: " + clientes.size());
        } catch (SQLException ex) {
            error("No fue posible consultar los clientes.", ex);
        }
    }

    private Cliente seleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente.");
            return null;
        }
        fila = tabla.convertRowIndexToModel(fila);
        return new Cliente((int) modelo.getValueAt(fila, 0),
                String.valueOf(modelo.getValueAt(fila, 1)),
                String.valueOf(modelo.getValueAt(fila, 2)),
                String.valueOf(modelo.getValueAt(fila, 3)),
                String.valueOf(modelo.getValueAt(fila, 4)), null);
    }

    private void abrirFormulario(Cliente actual) {
        boolean edicion = actual != null;
        JTextField nit = new JTextField(edicion ? actual.getNit() : "", 20);
        JTextField razon = new JTextField(edicion ? actual.getRazonSocial() : "", 20);
        JTextField direccion = new JTextField(edicion ? actual.getDireccion() : "", 20);
        JComboBox<String> estado = new JComboBox<>(new String[]{"Activo", "Inactivo"});
        if (edicion) estado.setSelectedItem(actual.getEstado());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.add(new JLabel("NIT:")); formulario.add(nit);
        formulario.add(new JLabel("Razón social:")); formulario.add(razon);
        formulario.add(new JLabel("Dirección:")); formulario.add(direccion);
        formulario.add(new JLabel("Estado:")); formulario.add(estado);

        int opcion = JOptionPane.showConfirmDialog(this, formulario,
                edicion ? "Editar cliente" : "Nuevo cliente",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion != JOptionPane.OK_OPTION) return;

        Cliente cliente = new Cliente(edicion ? actual.getIdCliente() : 0,
                nit.getText().trim(), razon.getText().trim(), direccion.getText().trim(),
                (String) estado.getSelectedItem(), null);
        try {
            service.guardar(cliente);
            JOptionPane.showMessageDialog(this, "El cliente se guardó correctamente.");
            cargarClientes();
        } catch (IllegalArgumentException | SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "No fue posible guardar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarSeleccionado() {
        Cliente cliente = seleccionado();
        if (cliente == null) return;
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Confirma marcar como Inactivo a " + cliente.getRazonSocial() + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirmacion != JOptionPane.YES_OPTION) return;
        try {
            service.eliminar(cliente.getIdCliente());
            JOptionPane.showMessageDialog(this, "El cliente fue marcado como Inactivo.");
            cargarClientes();
        } catch (SQLException ex) {
            error("No fue posible eliminar el cliente.", ex);
        }
    }

    private void error(String mensaje, Exception ex) {
        JOptionPane.showMessageDialog(this, mensaje + "\n" + ex.getMessage(),
                "Gestión administrativa", JOptionPane.ERROR_MESSAGE);
    }
}
