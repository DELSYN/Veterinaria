/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PayPal;

import com.paypal.orders.*;
import com.paypal.http.HttpResponse;
import java.io.IOException;
import java.util.Arrays;
/**
 *
 * @author paull
 */
public class CreateOrder {
    private PayPalClient payPalClient;
    private String lastOrderId;
    
    public CreateOrder(){
        payPalClient = new PayPalClient();
    }
    
    public String createOrder(String monto) throws IOException{
        OrdersCreateRequest request = new OrdersCreateRequest();
        request.prefer("return=representation");

        OrderRequest orderRequest = new OrderRequest();
        orderRequest.checkoutPaymentIntent("CAPTURE");
        
        ApplicationContext applicationContext = new ApplicationContext()
            .returnUrl("http://localhost:8080/paypalReturn")
            .cancelUrl("http://localhost:8080/paypalCancel");
        orderRequest.applicationContext(applicationContext);
        
        PurchaseUnitRequest purchaseUnit = new PurchaseUnitRequest()
            .amountWithBreakdown(new AmountWithBreakdown()
                .currencyCode("USD")
                .value(monto));

        orderRequest.purchaseUnits(Arrays.asList(purchaseUnit));
        request.requestBody(orderRequest);

        HttpResponse<Order> response = payPalClient.client().execute(request);
        lastOrderId = response.result().id();

        String approvalUrl = null;
        for (LinkDescription link : response.result().links()) {
            if (link.rel().equals("approve")) {
                approvalUrl = link.href();
            }
        }
        return approvalUrl;
    }

    public String getLastOrderId() {
        return lastOrderId;
    }

}
