/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;


import conexion.Conexion;
import BLL.Administrador;
import BLL.sesionUser;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author USUARIO
 */
public class AdministradorDAO {
    Conexion cx;

    public AdministradorDAO() {
        cx = new Conexion();
    }
    public String validarLoginAdm(String cedula, String contraseña){
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        
        /*
        en este try se realiza la conexión y se verifica que si se encuentra el registro
        el login es valido.
        */
        try{
            con = cx.conectar();
            
            //verificar si existe la cedula
            String sqlCedula = "SELECT * FROM Administradores WHERE cedula = ?";
            ps = con.prepareStatement(sqlCedula);
            ps.setString(1, cedula);
            rs = ps.executeQuery();
            
            if (!rs.next()){
                return "NO_EXISTE";
            }
            
            //verificar si la contraseña coincide
            String sqlLogin = "SELECT * FROM Administradores WHERE cedula = ? AND contraseña = ?";
            ps = con.prepareStatement(sqlLogin);
            ps.setString(1, cedula);
            ps.setString(2, contraseña);
            rs = ps.executeQuery();
            
            if (rs.next()){
                Administrador adm = new Administrador();
                adm.setCedula(rs.getString("cedula"));
                sesionUser.setCedulaUsuario(adm.getCedula());
                return rs.getString("nombre");
            } else{
                return "CONTRASEÑA_INCORRECTA";
            }
            
            /*
            en el catch se realiza el evento de excepción, si ocurre un error,
            se mostrará en el terminal el error que se dió y porqué no se realizó el login
            */
        } catch (SQLException e){
            e.printStackTrace();
            return "ERROR";
        } finally{
            
            /*
            cerrar conexiones
            */
            try{
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
    }
    public boolean IngresarAdministrador(Administrador adm){
        PreparedStatement ps = null;
        Connection con = null;
        try{
            con = cx.conectar();
            String sql = "INSERT INTO Administradores (cedula, nombre, edad, correo,contraseña) VALUES (?, ?, ?, ?,?)";
            ps = con.prepareStatement(sql); 
            ps.setString(1, adm.getCedula());
            ps.setString(2, adm.getNombre());
            ps.setInt(3, adm.getEdad());
            ps.setString(4, adm.getCorreo());
            ps.setString(5, adm.getContraseña());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            /*
            este try catch cierra los recursos de la DB que se abrió,
            para evitar fugas de memoria y conexiones abiertas innecesarias.
            */
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    //aqui obtenmos al empleado
    public List<Administrador> obtenerLosAdministradores() {
    List<Administrador> lista = new ArrayList<>();
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "SELECT * FROM Administradores");
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Administrador m = new Administrador();
            m.setId(rs.getInt("id"));
            m.setCedula(rs.getString("cedula"));
            m.setNombre(rs.getString("nombre"));
            m.setEdad(rs.getInt("edad"));
            m.setCorreo(rs.getString("correo"));
            m.setContraseña(rs.getString("contraseña"));
            lista.add(m);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}
    
    public boolean eliminarAdministrador(int id) {
    boolean eliminado = false;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "DELETE FROM Administradores WHERE id = ?")) {

        ps.setInt(1, id);

        eliminado = ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return eliminado;
}
    
    public boolean actualizarContraseña(String cedula, String contraseña) {
    String sql = "UPDATE Administradores SET contraseña = ? WHERE cedula = ?";
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, contraseña);
        ps.setString(2, cedula);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}
