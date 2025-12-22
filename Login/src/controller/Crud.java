package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Conexion;

import model.Conexion;

public class Crud {

    public void agregar(String rut, String nombres, String apellidos, String telefono, int saldo,
            String ciudad, String pago, String cabana, int ocupantes, int dias, int total) {

        String sql = "INSERT INTO clientes (rut, nombres, apellidos, telefono, saldo, ciudad, tipo_pago, tipo_cabana, ocupantes, dias_estadia, valor_total) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Conexion conexionDB = new Conexion();
            Connection conexionActiva = conexionDB.establecerConexion();
            PreparedStatement consultaSQL = conexionActiva.prepareStatement(sql);

            consultaSQL.setString(1, rut);
            consultaSQL.setString(2, nombres);
            consultaSQL.setString(3, apellidos);
            consultaSQL.setString(4, telefono);
            consultaSQL.setInt(5, saldo);
            consultaSQL.setString(6, ciudad);
            consultaSQL.setString(7, pago);
            consultaSQL.setString(8, cabana);
            consultaSQL.setInt(9, ocupantes);
            consultaSQL.setInt(10, dias);
            consultaSQL.setInt(11, total);

            consultaSQL.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro guardado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
        
        
        
        
        
    }
    
    
     

    

}
