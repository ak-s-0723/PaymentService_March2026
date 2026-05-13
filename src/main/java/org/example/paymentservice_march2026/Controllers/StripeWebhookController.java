package org.example.paymentservice_march2026.Controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StripeWebhookController {

    @PostMapping("/stripeWebhook")
    public void respondToEvents(@RequestBody String event) {
        System.out.println(event);
    }
}


//http://localhost:8080 --ngrok-> http://anuragkhanna_best_instreuctor_in_Scaler/stripeWebhook
//
//
//http://anuragkhanna_best_instreuctor_in_Scaler/stripeWebhook this needs to be registered on stripe
//payment_link.generated
//payment.completed