/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BLL.Mascota;
import conexion.Conexion;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author USUARIO
 */
public class MascotaDAO {
    Conexion cx;

    public MascotaDAO() {
        cx = new Conexion();
    }
    
    /*crear metodo de tipo boolean con nombre de clase en BLL y objeto a crear,
    el metodo es de tipo boolean porque solo necesitamos saber si se realizó la inserción correcta
    se usa un try catch para que si se cumple la función del metodo (registrar en la tabla) mande un true,
    caso contrario se ejecutará la SQLException, devolviendo un false.
    */
    
    /**
     * 
     * @param mascota
     * @param cedulaUsuario
     * @return 
     */
    public boolean IngresarMascota(Mascota mascota, String cedulaUsuario){
        PreparedStatement ps = null;
        Connection con = null;
        try{
            con = cx.conectar();
            String sql = "INSERT INTO Mascota (nombre, edad, fecha_nacimiento, tamaño, tipo_animal, sexo, cédula_usuario) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, mascota.getNombre());
            ps.setInt(2, mascota.getEdad());
            ps.setString(3, mascota.getFecha_nacimiento());
            ps.setString(4, mascota.getTamaño());
            ps.setString(5, mascota.getTipo_animal());
            ps.setString(6, mascota.getSexo());
            ps.setString(7, cedulaUsuario);
            ps.executeUpdate();
            return true;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        } finally{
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
     * @param cedulaUsuario
     * @return 
     */
    public List<Mascota> obtenerMascotas(String cedulaUsuario) {
        List<Mascota> lista;
        lista = new ArrayList<>();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = null;
        try {
            con = cx.conectar();
            String sql = "SELECT id_mascota, nombre, edad, fecha_nacimiento, tamaño, tipo_animal, sexo FROM Mascota WHERE cédula_usuario = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, cedulaUsuario);
            rs = ps.executeQuery();

            while (rs.next()) {
                //System.out.println("Mascota encontrada: " + rs.getString("nombre"));
                Mascota m = new Mascota();
                m.setId(rs.getInt("id_mascota"));
                m.setNombre(rs.getString("nombre"));
                m.setEdad(rs.getInt("edad"));
                m.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                m.setTamaño(rs.getString("tamaño"));
                m.setTipo_animal(rs.getString("tipo_animal"));
                m.setSexo(rs.getString("sexo"));
                lista.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return lista;
    }
    
    /**
     * 
     * @param idMascota
     * @param cedulaUsuario
     * @return 
     */
    public Mascota obtenerMascotaPorId(int idMascota, String cedulaUsuario) {
    Mascota mascota = null;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "SELECT id_mascota, nombre, edad, fecha_nacimiento, tamaño, tipo_animal, sexo " +
             "FROM Mascota WHERE id_mascota = ? AND cédula_usuario = ?")) {

        ps.setInt(1, idMascota);
        ps.setString(2, cedulaUsuario);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                mascota = new Mascota();
                mascota.setId(rs.getInt("id_mascota"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                mascota.setTamaño(rs.getString("tamaño"));
                mascota.setTipo_animal(rs.getString("tipo_animal"));
                mascota.setSexo(rs.getString("sexo"));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return mascota;
}
    /**
     * 
     * @param mascota
     * @param idMascota
     * @param cedulaUsuario
     * @return 
     */
    public boolean actualizarMascota(Mascota mascota, int idMascota, String cedulaUsuario) {
    boolean actualizado = false;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "UPDATE Mascota SET nombre = ?, edad = ?, fecha_nacimiento = ?, tamaño = ?, tipo_animal = ?, sexo = ? " +
             "WHERE id_mascota = ? AND cédula_usuario = ?")) {

        ps.setString(1, mascota.getNombre());
        ps.setInt(2, mascota.getEdad());
        ps.setString(3, mascota.getFecha_nacimiento());
        ps.setString(4, mascota.getTamaño());
        ps.setString(5, mascota.getTipo_animal());
        ps.setString(6, mascota.getSexo());
        ps.setInt(7, idMascota);
        ps.setString(8, cedulaUsuario);

        actualizado = ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return actualizado;
}
    /**
     * 
     * @param idMascota
     * @param cedulaUsuario
     * @return 
     */
    public boolean eliminarMascota(int idMascota, String cedulaUsuario) {
    boolean eliminado = false;
    try (Connection con = cx.conectar();
         PreparedStatement ps = con.prepareStatement(
             "DELETE FROM Mascota WHERE id_mascota = ? AND cédula_usuario = ?")) {

        ps.setInt(1, idMascota);
        ps.setString(2, cedulaUsuario);

        eliminado = ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return eliminado;
}

    /**
     * 
     * @param cedulaUsuario
     * @return 
     */
    public List<String> obtenerNombresMascotasPorUsuario(String cedulaUsuario){
        List<String> nombres = new ArrayList<>();
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "SELECT nombre FROM Mascota WHERE cédula_usuario=?")){
            
            ps.setString(1, cedulaUsuario);
            
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    nombres.add(rs.getString("nombre"));
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return nombres;
    }
    
    public Mascota obtenerMascotaPorNombreYUsuario(String nombre, String cedulaUsuario) {
        Mascota mascota = null;
        try (Connection con = cx.conectar();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT * FROM Mascota WHERE nombre=? AND cédula_usuario=?")) {
            ps.setString(1, nombre);
            ps.setString(2, cedulaUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    mascota = new Mascota();
                    mascota.setId(rs.getInt("id_mascota"));
                    mascota.setNombre(rs.getString("nombre"));
                    mascota.setEdad(rs.getInt("edad"));
                    mascota.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                    mascota.setTamaño(rs.getString("tamaño"));
                    mascota.setTipo_animal(rs.getString("tipo_animal"));
                    mascota.setSexo(rs.getString("sexo"));
                    mascota.setEspecie(rs.getString("especie"));
                    mascota.setEstadoReproductivo(rs.getString("estado_reproductivo"));
                    mascota.setVacunacion(rs.getString("vacunacion"));
                    mascota.setDesparasitacion(rs.getString("desparasitacion"));
                    mascota.setEnfermedades(rs.getInt("enfermedades"));
                    mascota.setCirugias(rs.getInt("cirugias"));
                    mascota.setAlergias(rs.getInt("alergias"));
                    mascota.setMedicacion(rs.getInt("medicacion"));
                    mascota.setCedulaUsuario(rs.getString("cédula_usuario"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mascota;
    }

    
    public Mascota obtenerMascotaCompleta(int idMascota, String cedulaUsuario){
        Mascota mascota = null;
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM Mascota WHERE id_mascota=? AND cédula_usuario=?")){
            
            ps.setInt(1, idMascota);
            ps.setString(2, cedulaUsuario);
            
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    mascota = new Mascota();
                    mascota.setId(rs.getInt("id_mascota"));
                    mascota.setNombre(rs.getString("nombre"));
                    mascota.setEdad(rs.getInt("edad"));
                    mascota.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                    mascota.setTamaño(rs.getString("tamaño"));
                    mascota.setTipo_animal(rs.getString("tipo_animal"));
                    mascota.setSexo(rs.getString("sexo"));

                    // adicionales
                    mascota.setEspecie(rs.getString("especie"));
                    mascota.setEstadoReproductivo(rs.getString("estado_reproductivo"));
                    mascota.setVacunacion(rs.getString("vacunacion"));
                    mascota.setDesparasitacion(rs.getString("desparasitacion"));
                    mascota.setEnfermedades(rs.getInt("enfermedades"));
                    mascota.setCirugias(rs.getInt("cirugias"));
                    mascota.setAlergias(rs.getInt("alergias"));
                    mascota.setMedicacion(rs.getInt("medicacion"));
                }
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return mascota;
    }
    
    public boolean actualizarMascotaCompleta(Mascota mascota, int idMascota, String cedulaUsuario){
        boolean actualizado = false;
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "UPDATE Mascota SET especie=?, estado_reproductivo=?, vacunacion=?, desparasitacion=?, "+
                        "enfermedades=?, cirugias=?, alergias=?, medicacion=? " +
                        "WHERE id_mascota=? AND cédula_usuario=?")){
            ps.setString(1, mascota.getEspecie());
            ps.setString(2, mascota.getEstadoReproductivo());
            ps.setString(3, mascota.getVacunacion());
            ps.setString(4, mascota.getDesparasitacion());
            ps.setInt(5, mascota.getEnfermedades());
            ps.setInt(6, mascota.getCirugias());
            ps.setInt(7, mascota.getAlergias());
            ps.setInt(8, mascota.getMedicacion());
            ps.setInt(9, idMascota);
            ps.setString(10, cedulaUsuario);
            
            actualizado = ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return actualizado;
    }
}
