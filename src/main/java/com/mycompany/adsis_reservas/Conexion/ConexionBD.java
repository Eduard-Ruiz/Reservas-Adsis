/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.adsis_reservas.Conexion;

/**
 *
 * @author RuizX
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/reservas_adsis";
    private static final String USER = "root";   // cambia por tu usuario de MySQL
    private static final String PASS = "MyNewPass1";       // cambia por tu contraseña de MySQL
    private static Connection con = null;

    // Método para obtener la conexión (singleton: siempre una sola conexión abierta)
    public static Connection getConexion() {
        if (con == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // Driver de MySQL
                con = DriverManager.getConnection(URL, USER, PASS);
                System.out.println(" Conexión establecida con la BD");
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println(" Error en la conexión: " + e.getMessage());
            }
        }
        return con;
    }

    // Método para cerrar la conexión
    public static void cerrarConexion() {
        if (con != null) {
            try {
                con.close();
                con = null;
                System.out.println(" Conexión cerrada");
            } catch (SQLException e) {
                System.err.println(" Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
