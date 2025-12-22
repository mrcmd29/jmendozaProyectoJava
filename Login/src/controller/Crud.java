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

    public void grabar(String rut, String nombres, String apellidos, String telefono, String tipoCabana, String tipoPago, String ocupantes, String saldo, String dias) {
        String sql = "INSERT INTO clientes (rut, nombres, apellidos," + "telefono, tipo_cabana, tipo_pago, ocupantes, saldo, dias_estadia) VALUES (?,?,?,?,?,?,?,?,?)";

        try {
            Conexion conexionDB = new Conexion();
            Connection conexionActiva = conexionDB.establecerConexion();

            PreparedStatement consultaSQL = conexionActiva.prepareStatement(sql);
            consultaSQL.setString(1, rut);
            consultaSQL.setString(2, nombres);
            consultaSQL.setString(3, apellidos);
            consultaSQL.setString(4, telefono);
            consultaSQL.setString(5, tipoCabana);
            consultaSQL.setString(6, tipoPago);
            consultaSQL.setString(7, ocupantes);
            consultaSQL.setString(8, saldo);
            consultaSQL.setString(9, dias);

            consultaSQL.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cliente ingresado exitosamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Hay un error en el ingreso");

        }
    }

    public DefaultTableModel mostrarDatos() {
        // 1. Definimos los títulos
        String[] titulos = {"Rut", "Nombre", "Apellido", "Teléfono", "Cabaña", "Medio Pago", "Ocupantes", "Saldo", "Días"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        // 2. Consulta SQL
        String sql = "SELECT rut, nombres, apellidos, telefono, tipo_cabana, tipo_pago, ocupantes, saldo, dias_estadia FROM clientes";

        try {
            Conexion con = new Conexion();
            Connection cn = con.establecerConexion();
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            String[] datos = new String[9]; // Para guardar los 9 campos

            while (rs.next()) {
                datos[0] = rs.getString("rut");
                datos[1] = rs.getString("nombres");
                datos[2] = rs.getString("apellidos");
                datos[3] = rs.getString("telefono");
                datos[4] = rs.getString("tipo_cabana");
                datos[5] = rs.getString("tipo_pago");
                datos[6] = rs.getString("ocupantes");
                datos[7] = rs.getString("saldo");
                datos[8] = rs.getString("dias_estadia");

                // ¡MUY IMPORTANTE!: Agregar la fila al modelo
                modelo.addRow(datos);
            }
        } catch (Exception e) {
            System.out.println("Error al mostrar datos: " + e.toString());
        }
        return modelo; // Retornamos la tabla llena
    }

}
