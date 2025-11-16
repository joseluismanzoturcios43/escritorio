/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bestcoffe;



/**
 *
 * @author Lenovo
 */

    
    

import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class metodo_SQL {


    private static Connection conexion;
    private static PreparedStatement sentencia_preparada;
    private static ResultSet resultado;

    conexionBD conecionbd = new conexionBD(); 
    
    public void agregarrproducto(String id_producto, String nombre, double precio, int stock, String sabor) {

        

            
            String consulta = "INSERT INTO productos (id_producto, nombre,sabor, precio, stock) VALUES (?, ?, ?, ?,? )";

            try {
            conexion = conecionbd.conexion();
            if (conexion == null) return;
            
            
            sentencia_preparada = conexion.prepareStatement(consulta);
            sentencia_preparada.setString(1, id_producto);
            sentencia_preparada.setString(2, nombre);
            sentencia_preparada.setString(3, sabor);
            sentencia_preparada.setDouble(4, precio);
            sentencia_preparada.setInt(5, stock);
            int i = sentencia_preparada.executeUpdate();

            
            
            if (i > 0) {
                JOptionPane.showMessageDialog(null, " Producto guardado con éxito.");
            } else {
                JOptionPane.showMessageDialog(null, " Error al guardar. (0 filas afectadas)");
            }

            // ¡Elimina esta línea! El cierre se maneja en el bloque finally para mayor seguridad.
            // conexion.close(); 

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error SQL al guardar: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            System.err.println("Error: " + e); // Para depuración
            
        } finally {
            // Cierre de recursos (Corregido el doble try-catch que tenías)
            try {
                if (sentencia_preparada != null) sentencia_preparada.close();
                if (conexion != null) conexion.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar recursos: " + ex.getMessage());
            }
        }
    }
    
  
    
    public void modificarProducto(String id_producto, String nombre, String sabor, double precio, int stock) {
        // ... (Implementación de UPDATE similar a registrarproducto)
        JOptionPane.showMessageDialog(null, "Método modificarProducto llamado. Implementación pendiente.");
    }

    
    public void eliminarProducto(String id_producto) {
        // ... (Implementación de DELETE similar a registrarproducto)
        JOptionPane.showMessageDialog(null, "Método eliminarProducto llamado. Implementación pendiente.");
    }
    
     private void BtnmostrarActionPerformed(java.awt.event.ActionEvent evt) {  
        // ... (Implementación de DELETE similar a registrarproducto)
        JOptionPane.showMessageDialog(null, "Método mostrarprocuducto llamado. Implementación pendiente.");
    
     }
    private static class conexionBD {

        public conexionBD() {
        }

        private Connection conexion() {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }
}
