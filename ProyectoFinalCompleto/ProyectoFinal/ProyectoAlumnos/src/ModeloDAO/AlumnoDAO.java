package ModeloDAO;

import Conexion.Conexion;
import MisInterfaces.AlumnoInterface;
import Modelo.Alumno;
import java.sql.*;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.ArrayList;

public class AlumnoDAO  implements AlumnoInterface{
    
    Conexion con = new Conexion();
    
    
    @Override
    public void agregar(Alumno c) {
        PreparedStatement ps = null;
        Connection conn = null;
        try {
            String sql = "INSERT INTO Alumno (codalu, nomalu, gralu, not1alu, not2alu, not3alu, not4alu, resalu, notfalu) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            conn = con.getConexion();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setInt(3, c.getGrado());
            ps.setDouble(4, c.getNot1());
            ps.setDouble(5, c.getNot2());
            ps.setDouble(6, c.getNot3());
            ps.setDouble(7, c.getNot4());
            ps.setDouble(8, c.getResultado());
            ps.setString(9, c.getNotfalu());
            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(AlumnoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            // No cerramos conn porque la reutilizamos, solo cerramos el statement
        }
    }
 
    @Override
    public void eliminar(int codigo) {
        PreparedStatement ps = null;
        Connection conn = null;
        try {
            String sql = "delete from Alumno where codalu = ?";
            conn = con.getConexion();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(AlumnoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
        }
    }
 
    @Override
    public void modificar(Alumno c) {
       PreparedStatement ps = null;
       Connection conn = null;
    try {
        String sql = "UPDATE Alumno SET nomalu=?, gralu=?, not1alu=?, not2alu=?, not3alu=?, not4alu=?, resalu=?, notfalu=? WHERE codalu=?";
        conn = con.getConexion();
        ps = conn.prepareStatement(sql);
        ps.setString(1, c.getNombre());
        ps.setInt(2, c.getGrado());
        ps.setDouble(3, c.getNot1());
        ps.setDouble(4, c.getNot2());
        ps.setDouble(5, c.getNot3());
        ps.setDouble(6, c.getNot4());
        ps.setDouble(7, c.getResultado());
        ps.setString(8, c.getNotfalu());
        ps.setInt(9, c.getCodigo());  // ← El código va al final en el WHERE
        ps.executeUpdate();
    } catch (SQLException ex) {
        Logger.getLogger(AlumnoDAO.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try { if (ps != null) ps.close(); } catch (SQLException e) {}
    }
    }
 
    @Override
    public Alumno buscar(int codigo) {
        Alumno A = null; // variable local
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            String sql = "select * from Alumno where codalu = ?";
            conn = con.getConexion();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            rs = ps.executeQuery();
            if (rs.next()) { // solo esperamos uno
                A = new Alumno();
                A.setCodigo(rs.getInt("codalu"));
                A.setNombre(rs.getString("nomalu"));
                A.setGrado(rs.getInt("gralu"));
                A.setNot1(rs.getDouble("not1alu"));
                A.setNot2(rs.getDouble("not2alu"));
                A.setNot3(rs.getDouble("not3alu"));
                A.setNot4(rs.getDouble("not4alu"));
                A.setResultado(rs.getDouble("resultado"));
                A.setNotfalu(rs.getString("promedio"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(AlumnoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
        }
        return A;
    }
 
    @Override
    public ArrayList<Alumno> listar() {
        ArrayList<Alumno> val = new ArrayList<>(); // variable local
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            String sql = "select * from Alumno";
            conn = con.getConexion();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Alumno A = new Alumno();
                A.setCodigo(rs.getInt("codalu"));
                A.setNombre(rs.getString("nomalu"));
                A.setGrado(rs.getInt("gralu"));
                A.setNot1(rs.getDouble("not1alu"));
                A.setNot2(rs.getDouble("not2alu"));
                A.setNot3(rs.getDouble("not3alu"));
                A.setNot4(rs.getDouble("not4alu"));
                A.setResultado(rs.getDouble("resalu"));
                A.setNotfalu(rs.getString("notfalu"));
                val.add(A);
            }
        } catch (SQLException ex) {
            Logger.getLogger(AlumnoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
        }
        return val;
    }
}