/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BLL.Usuario;
import BLL.sesionUser;
import PaqAdm.Cliente;
import conexion.Conexion;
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
 * @author paull
 */
public class UsuarioDAO {
    Conexion cx;

    public UsuarioDAO() {
        cx = new Conexion();
    }
    
    /*crear metodo de tipo boolean con nombre de clase en BLL y objeto a crear,
    el metodo es de tipo boolean porque solo necesitamos saber si se realizó la inserción correcta
    se usa un try catch para que si se cumple la función del metodo (registrar en la tabla) mande un true,
    caso contrario se ejecutará la SQLException, devolviendo un false.
    */
    
    /**
     * 
     * @param usuario
     * @return 
     */
     public Usuario obtenerUsuarioPorId(int iduser, String cedulaUsuario) {
    Usuario user = null;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "SELECT id_usuario,correo, nombre, cédula, contraseña, confirmar_contraseña, celular, direccion " +
             "FROM Usuario WHERE id_usuario = ? AND cédula = ?")) {

        ps.setInt(1, iduser);
        ps.setString(2, cedulaUsuario);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                user = new Usuario();
                user.setId_usuario(rs.getInt("id_usuario"));
                user.setCorreo(rs.getString("correo"));
                user.setNombre(rs.getString("nombre"));
                user.setCédula(rs.getString("cédula"));
                user.setContraseña(rs.getString("contraseña"));
                user.setConfirmar_contraseña(rs.getString("confirmar_contraseña"));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return user;
}
    public boolean IngresarUsuario(Usuario usuario){
        PreparedStatement ps = null;
        Connection con = null;
        try{
            con = cx.conectar();
            String sql = "INSERT INTO Usuario (correo, nombre, cédula, contraseña, confirmar_contraseña,direccion,celular) VALUES (?,?, ?, ?, ?, ?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario.getCorreo());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getCédula());
            ps.setString(4, usuario.getContraseña());
            ps.setString(5, usuario.getConfirmar_contraseña());
            ps.setString(6, usuario.getDireccion());
            ps.setString(7,usuario.getCelular());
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
    
    /**
     * 
     * @param cedula
     * @param contraseña
     * @return 
     */
    public String validarLogin(String cedula, String contraseña){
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
            String sqlCedula = "SELECT * FROM Usuario WHERE cédula = ?";
            ps = con.prepareStatement(sqlCedula);
            ps.setString(1, cedula);
            rs = ps.executeQuery();
            
            if (!rs.next()){
                return "NO_EXISTE";
            }
            
            //verificar si la contraseña coincide
            String sqlLogin = "SELECT * FROM Usuario WHERE cédula = ? AND contraseña = ?";
            ps = con.prepareStatement(sqlLogin);
            ps.setString(1, cedula);
            ps.setString(2, contraseña);
            rs = ps.executeQuery();
            
            if (rs.next()){
                Usuario usuario = new Usuario();
                usuario.setCédula(rs.getString("cédula"));
                sesionUser.setCedulaUsuario(usuario.getCédula());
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
    
    /**
     * 
     * @param cedula
     * @return 
     */
    public Usuario obtenerUsuarioPorCedula(String cedula) {
        Usuario usuario = null;
        try (Connection con = cx.conectar();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT nombre, cédula, celular, correo, direccion,contraseña,confirmar_contraseña FROM Usuario WHERE cédula = ?")) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setCédula(rs.getString("cédula"));
                    usuario.setCelular(rs.getString("celular"));
                    usuario.setCorreo(rs.getString("correo"));
                    usuario.setDireccion(rs.getString("direccion"));
                    usuario.setContraseña(rs.getString("contraseña"));
                    usuario.setConfirmar_contraseña(rs.getString("confirmar_contraseña"));
                    
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    /**
     * 
     * @param usuario
     * @return 
     */
    //para la tabla del consulta
    public boolean actualizarUsuario(Usuario usuario){
        boolean actualizado = false;
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "UPDATE Usuario SET nombre=?, celular=?, correo=?, direccion=? WHERE cédula=?")){
            
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCelular());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getDireccion());
            ps.setString(5, usuario.getCédula());
            
            actualizado = ps.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return actualizado;
    }
    
    
    public boolean eliminarUsuarioPorCedula(String cedula) { 
        boolean eliminado = false; 
        String sql = "DELETE FROM Usuario WHERE cédula = ?"; 
        try (Connection con = cx.conectar(); 
                PreparedStatement ps = con.prepareStatement(sql)) { 
            ps.setString(1, cedula); 
            eliminado = ps.executeUpdate() > 0; 
        } catch (SQLException e) { 
            e.printStackTrace(); 
        } 
        return eliminado; 
    }
    
    public boolean eliminarUser(int id) {
    boolean eliminado = false;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "DELETE FROM Usuario WHERE id_usuario =?")) {

        ps.setInt(1, id);

        eliminado = ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return eliminado;
}
    //-------------------------------------------------------------para actalizar datos desde adm
    public boolean actualizarUsuarioA(Usuario usuario) {
    boolean actualizado = false;
    String sql = "UPDATE Usuario SET nombre = ?, celular = ?, correo = ?, direccion = ?, contraseña = ?, confirmar_contraseña = ? WHERE cédula = ?";
    
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getCelular());
        ps.setString(3, usuario.getCorreo());
        ps.setString(4, usuario.getDireccion());
        ps.setString(5, usuario.getContraseña());
        ps.setString(6, usuario.getConfirmar_contraseña());
        ps.setString(7, usuario.getCédula()); // condición WHERE

        actualizado = ps.executeUpdate() > 0;
        
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return actualizado;
}


    
    public List<Usuario> obtenerTodosUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "SELECT * FROM Usuario");
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Usuario m = new Usuario();
            m.setCorreo(rs.getString("correo"));
            m.setCédula(rs.getString("cédula"));
            m.setNombre(rs.getString("nombre"));
            m.setCelular(rs.getString("celular"));
            m.setDireccion(rs.getString("direccion"));
            m.setContraseña(rs.getString("contraseña"));
            m.setConfirmar_contraseña(rs.getString("confirmar_contraseña"));
            lista.add(m);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
    }
}


