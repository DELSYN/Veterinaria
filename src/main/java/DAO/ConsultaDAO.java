/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import BLL.Consulta;
import conexion.Conexion;
import java.sql.*;



/**
 *
 * @author paull
 */
public class ConsultaDAO {
    Conexion cx;
    
    public ConsultaDAO() {
        cx = new Conexion();
    }
    
    public int registrarConsulta(Consulta consulta){
        int idGenerado = -1;
        try (Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Consulta (motivo, fecha, hora, precio, id_mascota, cédula_usuario) VALUES (?, ?, ?, ?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, consulta.getMotivo());
            ps.setString(2, consulta.getFecha());
            ps.setString(3, consulta.getHora());
            ps.setDouble(4, consulta.getPrecio());
            ps.setInt(5, consulta.getIdMascota());
            ps.setString(6, consulta.getCedulaUsuario());
            
            int filas = ps.executeUpdate();
            if(filas>0){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    idGenerado = rs.getInt(1);
                    consulta.setIdConsulta(idGenerado);
                }
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        }
        return idGenerado;
    }
    
    public boolean eliminarConsulta(int idConsulta){
        boolean eliminado = false;
        try(Connection con = cx.conectar();
                PreparedStatement ps = con.prepareStatement(
                "DELETE FROM Consulta WHERE id_consulta= ?")){
            
            ps.setInt(1, idConsulta);
            eliminado = ps.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return eliminado;
    }
}
