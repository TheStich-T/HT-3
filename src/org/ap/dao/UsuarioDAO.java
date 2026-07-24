package org.ap.dao;

import org.ap.model.Usuario;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import org.ap.util.Conexion;
//Data Acces Object, Objeto de acceso a los datos ---> MYSQL usando Conexion
public class UsuarioDAO {

    //inicioSesion
    public Usuario iniciarSesion(String username, String passwordHash) {
        Usuario usuario = null;
        String sql = "{call sp_iniciar_sesion(?,?)}";

        //try-with-resources ---> al final el try, los recursos se cierran auto
        try (Connection conexion = Conexion.getInstancia().conectar();
                    CallableStatement consulta = conexion.prepareCall(sql)) {
            
            consulta.setString(1, username);
            consulta.setString(2, passwordHash);
        
                try (ResultSet tablaResultado = consulta.executeQuery()){
                    //comprovar que
                      if (tablaResultado.next()) {
                          usuario = new Usuario();
                          usuario.setId(tablaResultado.getInt(1));
                          usuario.setUsername(tablaResultado.getString(2));
                          usuario.setRol(tablaResultado.getString(3));
                      }
                }
        } catch (SQLException e) {
            System.err.println("Error en Iniciar Sesion: " + e.getMessage());
        }

        return usuario;
    }

    //registrarUsuario
    public boolean registrarUsuario(String username, String passwordHash, String rol) {

        return false;
    }
}