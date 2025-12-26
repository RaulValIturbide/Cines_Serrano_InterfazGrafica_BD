/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

import Interfaz.Vistas.VentanaError;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author baske
 */
public class VentanaMensaje {
    
    
    
    public static void mostrarError(java.awt.Component padre,ResultadoDTO res){
        VentanaError ventanaError = new VentanaError(res);
        
        java.awt.Window ancestro = javax.swing.SwingUtilities.getWindowAncestor(padre);
        
        JDialog ventana = new JDialog(ancestro,"Error",JDialog.ModalityType.APPLICATION_MODAL);
        ventana.setContentPane(ventanaError);
        ventana.pack();
        ventana.setLocationRelativeTo(padre);
        ventana.setResizable(false);
        ventana.setVisible(true);      
    }
    
    public static void mostrarCorrecto(java.awt.Component padre,String mensaje){
        VentanaError ventanaError = new VentanaError(mensaje);
        
        java.awt.Window ancestro = javax.swing.SwingUtilities.getWindowAncestor(padre);
        
        JDialog ventana = new JDialog(ancestro,"Correcto",JDialog.ModalityType.APPLICATION_MODAL);
        ventana.setContentPane(ventanaError);
        ventana.pack();
        ventana.setLocationRelativeTo(padre);
        ventana.setResizable(false);
        ventana.setVisible(true);      
    }
}
