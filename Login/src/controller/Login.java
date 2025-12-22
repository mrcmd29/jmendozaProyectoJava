
package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Conexion;


public class Login {
    public ResultSet validarUsuario(String usuario, String clave) throws SQLException {
        Conexion conectarse = new Conexion();
        Connection conexion = conectarse.establecerConexion();
        if (conexion == null){
            return null;
        }
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ? ";
        
        PreparedStatement consultaLogin = conexion.prepareStatement(sql);
        consultaLogin.setString(1, usuario);
        consultaLogin.setString(2, clave);
        return consultaLogin.executeQuery();
        
               
    }
    
}
