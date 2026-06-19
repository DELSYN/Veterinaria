/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import BLL.Servicio;
import conexion.*;
import java.sql.*;

/**
 *
 * @author paull
 */
public class ServicioDAO {
    Conexion cx;
    
    public ServicioDAO(){
        cx = new Conexion();
    }
    
    public int registrarServicio(Servicio servicio){
        int idGenerado = -1;
        try (Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Servicio (servicio, fecha, hora, precio, id_mascota, cédula_usuario) VALUES (?, ?, ?, ?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, servicio.getServicio());
            ps.setString(2, servicio.getFecha());
            ps.setString(3, servicio.getHora());
            ps.setDouble(4, servicio.getPrecio());
            ps.setInt(5, servicio.getIdMascota());
            ps.setString(6, servicio.getCedulaUsuario());
            
            int filas = ps.executeUpdate();
            if(filas > 0){
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()){
                    idGenerado = rs.getInt(1);
                    servicio.setIdServicio(idGenerado);
                }
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        }
        return idGenerado;
    }
    
    public boolean eliminarServicio(int idServicio){
        boolean eliminado = false;
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "DELETE FROM Servicio WHERE id_servicio = ?")){
            
            ps.setInt(1, idServicio);
            eliminado = ps.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return eliminado;
    }
}
