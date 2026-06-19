/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BLL;

/**
 *
 * @author paull
 */
public class sesionUser {
    private static String cedulaUsuario;
    private static String rolUsuario; //tanto de user como emple

    public static String getCedulaUsuario() {
        return cedulaUsuario;
    }

    public static void setCedulaUsuario(String cedula) {
        cedulaUsuario = cedula;
    }

    public static String getRolUsuario() {
        return rolUsuario;
    }

    public static void setRolUsuario(String rolUsuario) {
        sesionUser.rolUsuario = rolUsuario;
    }
    
    
    
}
