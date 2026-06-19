/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PayPal;

import com.paypal.core.*;

/**
 *
 * @author paull
 */
public class PayPalClient {
    private PayPalHttpClient client;
    
    public PayPalClient(){
        PayPalEnvironment environment = new PayPalEnvironment.Sandbox(
        "AcFkLH4OZXicoRaBL2sUmFqwRQJzTQyL0Fhm8ZdULnYVD_ZJI1zkpdiL_ddME1RhgpwM34ojqiUrJwWw",
        "EMUHvSeFXgX9q2Nerp3XzIZodW5eqJAqqRe0aBsR5uWzwk9tGu0zhPSJNQU1jrlytIfm8_iWCxR2j_vA"
        );
        client = new PayPalHttpClient(environment);
    }
    
    public PayPalHttpClient client(){
        return client;
    }
}
