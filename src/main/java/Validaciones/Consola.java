/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validaciones;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.time.LocalDate;
import java.time.format.*;

/**
 *
 * @author USUARIO
 */
public class Consola {
    public static void validarIngresoNumeros(java.awt.event.KeyEvent evt, int maxDigitos){
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)){    
            evt.consume();
        }
        else{
            JTextField txt = (JTextField)evt.getComponent(); 
            int lon = txt.getText().length();
            if(lon >= maxDigitos)
            {
               evt.consume();
            }
        }
    }
    //-----------------------------------------------------------------------------
    public static void validarIngresoLetras(java.awt.event.KeyEvent evt, int maxCaracteres){
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && c!=' '){    
            evt.consume();
        }
        else{
            JTextField txt = (JTextField)evt.getComponent(); 
            int lon = txt.getText().length();
            if(lon >= maxCaracteres){
               evt.consume();
            }
            else
            {
                c = Character.toUpperCase(c);
                evt.setKeyChar(c);
            }
        }
    } 
    //--------------------------------------------------------------------------------
   public static int confirmarSalidaJFrame(JFrame frame) {                                         
        int ret = JOptionPane.showConfirmDialog(
                  frame, // Componente padre (puede ser tu JFrame)
                  "¿Está seguro de que desea Salir?", // Mensaje
                  "Confirmación", // Título de la ventana
                  JOptionPane.YES_NO_OPTION // Tipo de opción
                  );        
       return ret;
    }
   
   
   public static boolean validarFechaNacimiento(String fechaStr){
       try{
           DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
           LocalDate fechaIngresada = LocalDate.parse(fechaStr, formato);
           LocalDate hoy = LocalDate.now();
           
           return !fechaIngresada.isAfter(hoy);
       }catch(DateTimeParseException e){
           return false;
       }
   }
   
   public static boolean validarFechaConSer(String fechaStr){
       try{
           DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
           LocalDate fechaIngresada = LocalDate.parse(fechaStr, formato);
           LocalDate hoy = LocalDate.now();
           
           return !fechaIngresada.isBefore(hoy);
       }catch (DateTimeParseException e){
           return false;
       }
   }
   
   
}
