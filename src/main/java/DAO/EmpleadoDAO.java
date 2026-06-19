/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import BLL.Empleado;
import BLL.sesionUser;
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
 * @author USUARIO
 */
public class EmpleadoDAO {
    Conexion cx;

    public EmpleadoDAO() {
        cx = new Conexion();
    }
    
    public String validarLoginEmple(String cedula, String contraseña){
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
            String sqlCedula = "SELECT * FROM Empleados WHERE cedula = ?";
            ps = con.prepareStatement(sqlCedula);
            ps.setString(1, cedula);
            rs = ps.executeQuery();
            
            if (!rs.next()){
                return "NO_EXISTE";
            }
            
            //verificar si la contraseña coincide
            String sqlLogin = "SELECT * FROM Empleados WHERE cedula = ? AND contraseña = ?";
            ps = con.prepareStatement(sqlLogin);
            ps.setString(1, cedula);
            ps.setString(2, contraseña);
            rs = ps.executeQuery();
            
            if (rs.next()){
                Empleado emple = new Empleado();
                emple.setCedula(rs.getString("cedula"));
                sesionUser.setCedulaUsuario(emple.getCedula());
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
    public boolean IngresarEmpleado(Empleado empleado){
        PreparedStatement ps = null;
        Connection con = null;
        try{
            con = cx.conectar();
            String sql = "INSERT INTO Empleados (nombre, cedula, edad, correo, celular, sexo,contraseña, discapacidad, detalle) VALUES (?,?, ?, ?,?, ?, ?,?,?)";
            ps = con.prepareStatement(sql);
            
            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getCedula());
            ps.setInt(3, empleado.getEdad());
            ps.setString(4, empleado.getCorreo());
            ps.setString(5, empleado.getCelular());
            ps.setString(6, empleado.getSexo());
            ps.setString(7, empleado.getContraseña());
            ps.setString(8, empleado.getDiscapacidad());
            ps.setString(9, empleado.getDetalle());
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
    public List<Empleado> obtenerLosEmpleados() {
    List<Empleado> lista = new ArrayList<>();
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "SELECT id_empleado, cedula, nombre, edad, correo, celular, sexo,contraseña, discapacidad FROM Empleados");
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Empleado m = new Empleado();
            m.setId(rs.getInt("id_empleado"));
            m.setCedula(rs.getString("cedula"));
            m.setNombre(rs.getString("nombre"));
            m.setEdad(rs.getInt("edad"));
            m.setCorreo(rs.getString("correo"));
            m.setCelular(rs.getString("celular"));
            m.setSexo(rs.getString("sexo"));
            m.setContraseña(rs.getString("contraseña"));
            m.setDiscapacidad(rs.getString("discapacidad"));
            lista.add(m);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}

    /**
     * 
     * @param cedula
     * @return 
     */
    public Empleado obtenerEmpleadoPorCedula(String cedula) {
        Empleado empleado = null;
        try (Connection con = cx.conectar();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT id_empleado, cedula, nombre, edad, correo, celular, sexo,contraseña, discapacidad FROM Empleados WHERE cedula = ?")) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    empleado = new Empleado();
                    empleado.setCedula(rs.getString("cedula"));
                    empleado.setNombre(rs.getString("nombre"));
                    empleado.setEdad(rs.getInt("edad"));
                    empleado.setCorreo(rs.getString("correo"));
                    empleado.setCelular(rs.getString("celular"));
                    empleado.setSexo(rs.getString("sexo"));
                    empleado.setContraseña(rs.getString("contraseña"));
                    empleado.setDiscapacidad(rs.getString("discapacidad"));
                    ;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return empleado;
    }
    
    public boolean eliminarEmpleado(int idEmpleado) {
    boolean eliminado = false;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "DELETE FROM Empleados WHERE id_empleado = ?")) {

        ps.setInt(1, idEmpleado);

        eliminado = ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return eliminado;
}
    // Eliminar empleado por cédula (si prefieres trabajar con cedula en vez de id) 
    public boolean eliminarEmpleadoPorCedula(String cedula) { 
        boolean eliminado = false; 
        String sql = "DELETE FROM Empleados WHERE cedula = ?"; 
        try (Connection con = cx.conectar(); 
                PreparedStatement ps = con.prepareStatement(sql)) { 
            ps.setString(1, cedula); 
            eliminado = ps.executeUpdate() > 0; 
        } catch (SQLException e) { 
            e.printStackTrace(); 
        } 
        return eliminado; 
    }
    
    public boolean actualizarContraseña(String cedula, String contraseña) {
    String sql = "UPDATE Empleados SET contraseña = ? WHERE cedula = ?";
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
