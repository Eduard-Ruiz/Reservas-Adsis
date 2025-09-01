/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.VistaFrm;

/**
 *
 * @author RuizX
 */


import com.mycompany.adsis_reservas.Conexion.ConexionBD;
import java.sql.Connection;
import javax.swing.*;
import java.awt.*;

public class FrmPrincipal extends JFrame {
    private JMenuBar menuBar;
    private JMenu menuGestion, menuSalir;
    private JMenuItem itemUsuarios, itemHabitaciones, itemReservas, itemSalir;
    private Connection conexion;

    public FrmPrincipal() {
        setTitle("🏨 Sistema de Reservas ADSIS");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        conexion = ConexionBD.getConexion();

        inicializarMenu();
        inicializarPortada();
        inicializarBotones();
    }

    private void inicializarMenu() {
        menuBar = new JMenuBar();
        menuGestion = new JMenu("Gestión");
        itemUsuarios = new JMenuItem("Usuarios");
        itemHabitaciones = new JMenuItem("Habitaciones");
        itemReservas = new JMenuItem("Reservas");

        itemUsuarios.addActionListener(e -> new FrmUsuarios(conexion).setVisible(true));
        itemHabitaciones.addActionListener(e -> new FrmHabitacion(conexion).setVisible(true));
        itemReservas.addActionListener(e -> new FrmReserva(conexion).setVisible(true));

        menuGestion.add(itemUsuarios);
        menuGestion.add(itemHabitaciones);
        menuGestion.add(itemReservas);

        menuSalir = new JMenu("Salir");
        itemSalir = new JMenuItem("Cerrar aplicación");
        itemSalir.addActionListener(e -> System.exit(0));
        menuSalir.add(itemSalir);

        menuBar.add(menuGestion);
        menuBar.add(menuSalir);
        setJMenuBar(menuBar);
    }

    private void inicializarPortada() {
        JPanel panelPortada = new JPanel(new BorderLayout());
        panelPortada.setBackground(new Color(0, 102, 204));
        panelPortada.setPreferredSize(new Dimension(700, 120));

        JLabel lblTitulo = new JLabel("🏨 Bienvenido al Sistema de Reservas ADSIS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);

        panelPortada.add(lblTitulo, BorderLayout.CENTER);
        add(panelPortada, BorderLayout.NORTH);
    }

    private void inicializarBotones() {
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 20, 20));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton btnUsuarios = new JButton("👤 Usuarios");
        JButton btnHabitaciones = new JButton("🛏 Habitaciones");
        JButton btnReservas = new JButton("📑 Reservas");

        btnUsuarios.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnHabitaciones.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnReservas.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btnUsuarios.addActionListener(e -> new FrmUsuarios(conexion).setVisible(true));
        btnHabitaciones.addActionListener(e -> new FrmHabitacion(conexion).setVisible(true));
        btnReservas.addActionListener(e -> new FrmReserva(conexion).setVisible(true));

        panelBotones.add(btnUsuarios);
        panelBotones.add(btnHabitaciones);
        panelBotones.add(btnReservas);

        add(panelBotones, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmPrincipal().setVisible(true));
    }
}
