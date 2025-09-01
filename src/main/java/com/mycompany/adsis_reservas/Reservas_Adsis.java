/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.adsis_reservas;

/**
 *
 * @author RuizX
 */


import com.mycompany.adsis_reservas.VistaFrm.FrmPrincipal;
import javax.swing.SwingUtilities;

public class Reservas_Adsis {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmPrincipal().setVisible(true);
        });
    }
}
