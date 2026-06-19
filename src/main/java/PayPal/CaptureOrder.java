/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PayPal;

import com.paypal.orders.*;
import com.paypal.http.HttpResponse;
import java.io.IOException;
/**
 *
 * @author paull
 */
public class CaptureOrder {
    private PayPalClient payPalClient;
    
    public CaptureOrder(){
        payPalClient = new PayPalClient();
    }
    
    public String captureOrder(String orderId) throws IOException{
        OrdersCaptureRequest request = new OrdersCaptureRequest(orderId);
        request.requestBody(new OrderRequest());
        HttpResponse<Order> response = payPalClient.client().execute(request);
        
        return response.result().status();
    }
}
