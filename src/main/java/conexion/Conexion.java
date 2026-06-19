/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author paull
 */
public class Conexion {

    public static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    Connection cx = null;
    
    //metodo conectar, se usa en las clases DAO para realizar la conexión a la DB.
    public Connection conectar(){
        try{
            Class.forName("org.sqlite.JDBC");
            cx = DriverManager.getConnection("jdbc:sqlite:Veterinaria.db");
            System.out.println("Conexion exitosa");
        } catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
        return cx;
        /*este try catch lo que hace es llamar a la DB dentro de la carpeta del proyecto
        y muestra en el terminal si se ha realizado la conexión, en caso de dar error
        se mostrará el error y el mensaje de porqué no se ha dado la conexión correctamente.
        */
    }   
    
    //metodo desconectar, se usa para cerrar la conexion a la DB.
    public void desconectar(){
        try{
            cx.close();
        } catch(SQLException e){
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}
