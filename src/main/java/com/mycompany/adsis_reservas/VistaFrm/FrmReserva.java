/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.VistaFrm;

/**
 *
 * @author RuizX
 */

import com.mycompany.adsis_reservas.DAO.ReservaDAO;
import com.mycompany.adsis_reservas.Modelo.Reserva;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class FrmReserva extends JFrame {
    private Connection conexion;
    private ReservaDAO reservaDAO;

    private JTextField txtId, txtUsuarioId, txtHabitacionId;
    private JTextField txtFechaInicio, txtFechaFin;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FrmReserva(Connection conexion) {
        this.conexion = conexion;
        this.reservaDAO = new ReservaDAO(conexion);

        setTitle("📑 Gestión de Reservas");
        setSize(800, 500);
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

        panelForm.add(new JLabel("Usuario ID:"));
        txtUsuarioId = new JTextField();
        panelForm.add(txtUsuarioId);

        panelForm.add(new JLabel("Habitación ID:"));
        txtHabitacionId = new JTextField();
        panelForm.add(txtHabitacionId);

        panelForm.add(new JLabel("Fecha Inicio (YYYY-MM-DD):"));
        txtFechaInicio = new JTextField();
        panelForm.add(txtFechaInicio);

        panelForm.add(new JLabel("Fecha Fin (YYYY-MM-DD):"));
        txtFechaFin = new JTextField();
        panelForm.add(txtFechaFin);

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

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Usuario ID", "Habitación ID", "Fecha Inicio", "Fecha Fin"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarReserva());
        btnActualizar.addActionListener(e -> actualizarReserva());
        btnEliminar.addActionListener(e -> eliminarReserva());
        btnBuscar.addActionListener(e -> buscarReserva());
        btnListar.addActionListener(e -> listarReservas());
    }

    private void agregarReserva() {
        try {
            int usuarioId = Integer.parseInt(txtUsuarioId.getText());
            int habitacionId = Integer.parseInt(txtHabitacionId.getText());
            LocalDate fechaInicio = LocalDate.parse(txtFechaInicio.getText());
            LocalDate fechaFin = LocalDate.parse(txtFechaFin.getText());

            Reserva r = new Reserva(0, usuarioId, habitacionId, fechaInicio, fechaFin);
            if (reservaDAO.agregar(r)) {
                JOptionPane.showMessageDialog(this, "Reserva agregada correctamente");
                listarReservas();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar reserva");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
        }
    }

    private void actualizarReserva() {
        try {
            int id = Integer.parseInt(txtId.getText());
            int usuarioId = Integer.parseInt(txtUsuarioId.getText());
            int habitacionId = Integer.parseInt(txtHabitacionId.getText());
            LocalDate fechaInicio = LocalDate.parse(txtFechaInicio.getText());
            LocalDate fechaFin = LocalDate.parse(txtFechaFin.getText());

            Reserva r = new Reserva(id, usuarioId, habitacionId, fechaInicio, fechaFin);
            if (reservaDAO.actualizar(r)) {
                JOptionPane.showMessageDialog(this, "Reserva actualizada correctamente");
                listarReservas();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar reserva");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
        }
    }

    private void eliminarReserva() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (reservaDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Reserva eliminada correctamente");
                listarReservas();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar reserva");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void buscarReserva() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Reserva r = reservaDAO.buscarPorId(id);
            if (r != null) {
                txtUsuarioId.setText(String.valueOf(r.getUsuarioId()));
                txtHabitacionId.setText(String.valueOf(r.getHabitacionId()));
                txtFechaInicio.setText(r.getFechaInicio().toString());
                txtFechaFin.setText(r.getFechaFin().toString());
            } else {
                JOptionPane.showMessageDialog(this, "Reserva no encontrada");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void listarReservas() {
        modeloTabla.setRowCount(0);
        List<Reserva> lista = reservaDAO.listar();
        for (Reserva r : lista) {
            modeloTabla.addRow(new Object[]{
                    r.getId(),
                    r.getUsuarioId(),
                    r.getHabitacionId(),
                    r.getFechaInicio(),
                    r.getFechaFin()
            });
        }
    }
}
