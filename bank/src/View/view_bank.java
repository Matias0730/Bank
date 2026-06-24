package View;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import Controller.logic_new_bank;

public class view_bank extends JFrame {

    private static final long serialVersionUID = 1L;

    public JButton btn_cuentas;
    public JButton btn_depositos;
    public JButton btn_pagos;
    public JButton btn_consultas;

    public JTable tb_cuentas;

    public view_bank() {

        setTitle("Bank");
        setSize(650, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        btn_cuentas = new JButton("Cuentas");
        btn_depositos = new JButton("Depósitos");
        btn_pagos = new JButton("Retiros");
        btn_consultas = new JButton("Consultas");


        JPanel panel_botones = new JPanel();

        panel_botones.setLayout(
            new GridLayout(4, 1, 10, 10)
        );

        panel_botones.add(btn_cuentas);
        panel_botones.add(btn_depositos);
        panel_botones.add(btn_pagos);
        panel_botones.add(btn_consultas);


        String[] columnas = {
            "Cuenta",
            "Depósito",
            "Retiro",
            "Saldo"
        };

        DefaultTableModel modelo =
            new DefaultTableModel(columnas, 0);

        tb_cuentas = new JTable(modelo);


        add(panel_botones, BorderLayout.WEST);

        add(
            new JScrollPane(tb_cuentas),
            BorderLayout.CENTER
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            view_bank vista = new view_bank();

            new logic_new_bank(vista);

            vista.setVisible(true);
        });
    }
}