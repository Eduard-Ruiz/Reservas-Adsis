/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.Modelo;

/**
 *
 * @author RuizX
 */


public class Usuario {
    private int id;
    private String nombre;
    private String usuario;
    private String correo;   // ✅ Campo agregado

    // 🔹 Constructor vacío
    public Usuario() {
    }

    // 🔹 Constructor con id, nombre, usuario, correo
    public Usuario(int id, String nombre, String usuario, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.correo = correo;
    }

    // 🔹 Constructor con id, nombre, usuario (el que pedía FrmUsuarios)
    public Usuario(int id, String nombre, String usuario) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
    }

    // 🔹 Constructor sin id (para inserts)
    public Usuario(String nombre, String usuario, String correo) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.correo = correo;
    }

    // ====== Getters y Setters ======
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return nombre + " (" + usuario + ")";
    }
}
