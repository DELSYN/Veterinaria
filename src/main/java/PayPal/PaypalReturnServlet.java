/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PayPal;
import PaqUser.Carrito;
import PaqUser.Principal;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author paull
 */
@WebServlet("/paypalReturn")
public class PaypalReturnServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // PayPal envía el parámetro "token" o "orderId"
        String orderId = request.getParameter("token");

        if (orderId != null) {
            CaptureOrder capture = new CaptureOrder();
            String status = capture.captureOrder(orderId);

            if ("COMPLETED".equals(status)) {
                // Mostrar mensaje en Swing y volver al frmCarrito
                javax.swing.SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(null,
                        "Su consulta ha sido pagada exitosamente",
                        "Pago completado",
                        JOptionPane.INFORMATION_MESSAGE);

                    // Abrir el formulario Carrito
                    Principal principal = new Principal(); // o tu instancia existente
                    Carrito carrito = Carrito.getInstance(principal);
                    carrito.setVisible(true);

                });

                response.getWriter().println("Pago finalizado con estado: " + status +
                        "Por favor, regrese al sistema de la veterinaria para visualizar su pago realizado");
            } else {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(null,
                        "El pago no se completó",
                        "Error de pago",
                        JOptionPane.ERROR_MESSAGE);

                    Principal principal = new Principal(); // o tu instancia existente
                    Carrito carrito = Carrito.getInstance(principal);
                    carrito.setVisible(true);

                });

                response.getWriter().println("El pago no se completó. Estado: " + status);
            }
        } else {
            javax.swing.SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null,
                    "No se recibió orderId/token desde PayPal",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

                Principal principal = new Principal(); // o tu instancia existente
                    Carrito carrito = Carrito.getInstance(principal);
                    carrito.setVisible(true);

            });

            response.getWriter().println("No se recibió orderId/token desde PayPal");
        }
    }
}

