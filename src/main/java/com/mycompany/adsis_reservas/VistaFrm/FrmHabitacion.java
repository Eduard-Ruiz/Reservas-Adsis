/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.VistaFrm;

/**
 *
 * @author RuizX
 */



import com.mycompany.adsis_reservas.DAO.HabitacionDAO;
import com.mycompany.adsis_reservas.Modelo.Habitacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class FrmHabitacion extends JFrame {
    private Connection conexion;
    private HabitacionDAO habitacionDAO;

    private JTextField txtId, txtNumero, txtTipo, txtPrecio;
    private JCheckBox chkDisponible;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FrmHabitacion(Connection conexion) {
        this.conexion = conexion;
        this.habitacionDAO = new HabitacionDAO(conexion);

        setTitle("🛏 Gestión de Habitaciones");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelForm.add(new JLabel("ID:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Número:"));
        txtNumero = new JTextField();
        panelForm.add(txtNumero);

        panelForm.add(new JLabel("Tipo:"));
        txtTipo = new JTextField();
        panelForm.add(txtTipo);

        panelForm.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelForm.add(txtPrecio);

        panelForm.add(new JLabel("Disponible:"));
        chkDisponible = new JCheckBox("Sí");
        panelForm.add(chkDisponible);

        add(panelForm, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new FlowLayout());
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnListar = new JButton("Listar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnListar);

        add(panelBotones, BorderLayout.CENTER);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Número", "Tipo", "Precio", "Disponible"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarHabitacion());
        btnActualizar.addActionListener(e -> actualizarHabitacion());
        btnEliminar.addActionListener(e -> eliminarHabitacion());
        btnBuscar.addActionListener(e -> buscarHabitacion());
        btnListar.addActionListener(e -> listarHabitaciones());
    }

    private void agregarHabitacion() {
        try {
            String numero = txtNumero.getText();
            String tipo = txtTipo.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            boolean disponible = chkDisponible.isSelected();

            Habitacion h = new Habitacion(0, numero, tipo, precio, disponible);
            if (habitacionDAO.agregar(h)) {
                JOptionPane.showMessageDialog(this, "Habitación agregada correctamente");
                listarHabitaciones();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar habitación");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio inválido");
        }
    }

    private void actualizarHabitacion() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String numero = txtNumero.getText();
            String tipo = txtTipo.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            boolean disponible = chkDisponible.isSelected();

            Habitacion h = new Habitacion(id, numero, tipo, precio, disponible);
            if (habitacionDAO.actualizar(h)) {
                JOptionPane.showMessageDialog(this, "Habitación actualizada correctamente");
                listarHabitaciones();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar habitación");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos");
        }
    }

    private void eliminarHabitacion() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (habitacionDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Habitación eliminada correctamente");
                listarHabitaciones();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar habitación");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void buscarHabitacion() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Habitacion h = habitacionDAO.buscarPorId(id);
            if (h != null) {
                txtNumero.setText(h.getNumero());
                txtTipo.setText(h.getTipo());
                txtPrecio.setText(String.valueOf(h.getPrecio()));
                chkDisponible.setSelected(h.isDisponible());
            } else {
                JOptionPane.showMessageDialog(this, "Habitación no encontrada");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void listarHabitaciones() {
        modeloTabla.setRowCount(0);
        List<Habitacion> lista = habitacionDAO.listar();
        for (Habitacion h : lista) {
            modeloTabla.addRow(new Object[]{
                    h.getId(),
                    h.getNumero(),
                    h.getTipo(),
                    h.getPrecio(),
                    h.isDisponible() ? "Sí" : "No"
            });
        }
    }
}
