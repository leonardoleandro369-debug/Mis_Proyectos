package Conexion;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
     public Connection conn;
 
    public Connection getConexion() {
        try {
            Class.forName("org.sqlite.JDBC");
            if (conn == null || conn.isClosed()) {  // Agregar esta verificación
                conn = DriverManager.getConnection("jdbc:sqlite:Registro.db");
            }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }
} 
