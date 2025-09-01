/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.VistaFrm;

/**
 *
 * @author RuizX
 */


import com.mycompany.adsis_reservas.DAO.UsuarioDAO;
import com.mycompany.adsis_reservas.Modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class FrmUsuarios extends JFrame {
    private Connection conexion;
    private UsuarioDAO usuarioDAO;

    private JTextField txtId, txtNombre, txtUsuario, txtCorreo;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public FrmUsuarios(Connection conexion) {
        this.conexion = conexion;
        this.usuarioDAO = new UsuarioDAO(conexion);

        setTitle("👤 Gestión de Usuarios");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // 🔹 Panel superior (formulario)
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelForm.add(new JLabel("ID:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panelForm.add(txtUsuario);

        panelForm.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        panelForm.add(txtCorreo);

        add(panelForm, BorderLayout.NORTH);

        // 🔹 Panel botones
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

        // 🔹 Tabla
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Usuario", "Correo"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.SOUTH);

        // 🔹 Eventos
        btnAgregar.addActionListener(e -> agregarUsuario());
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnBuscar.addActionListener(e -> buscarUsuario());
        btnListar.addActionListener(e -> listarUsuarios());
    }

    // 🔹 Métodos CRUD
    private void agregarUsuario() {
        String nombre = txtNombre.getText();
        String usuario = txtUsuario.getText();
        String correo = txtCorreo.getText();

        if (nombre.isEmpty() || usuario.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        Usuario u = new Usuario(0, nombre, usuario, correo);
        if (usuarioDAO.agregar(u)) {
            JOptionPane.showMessageDialog(this, "Usuario agregado correctamente");
            listarUsuarios();
        } else {
            JOptionPane.showMessageDialog(this, "Error al agregar usuario");
        }
    }

    private void actualizarUsuario() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            String usuario = txtUsuario.getText();
            String correo = txtCorreo.getText();

            Usuario u = new Usuario(id, nombre, usuario, correo);
            if (usuarioDAO.actualizar(u)) {
                JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente");
                listarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar usuario");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void eliminarUsuario() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (usuarioDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente");
                listarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar usuario");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void buscarUsuario() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Usuario u = usuarioDAO.buscarPorId(id);
            if (u != null) {
                txtNombre.setText(u.getNombre());
                txtUsuario.setText(u.getUsuario());
                txtCorreo.setText(u.getCorreo());
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }

    private void listarUsuarios() {
        modeloTabla.setRowCount(0);
        List<Usuario> lista = usuarioDAO.listar();
        for (Usuario u : lista) {
            modeloTabla.addRow(new Object[]{
                    u.getId(),
                    u.getNombre(),
                    u.getUsuario(),
                    u.getCorreo()
            });
        }
    }
}
