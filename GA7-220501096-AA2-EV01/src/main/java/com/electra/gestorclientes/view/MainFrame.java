package com.electra.gestorclientes.view;

import javax.swing.JFrame;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Gestor de Clientes - Electra Electrónica Avanzada S.A.S.");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(new ClientePanel(), BorderLayout.CENTER);
    }
}
