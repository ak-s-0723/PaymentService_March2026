package org.example.paymentservice_march2026.paymentgateways;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewayChooserStrategy {

    @Autowired
    private RazorpayPaymentGateway razorpayPaymentGateway;

    @Autowired
    private StripePaymentGateway stripePaymentGateway;

    public IPaymentGateway getBestPerformingPaymentGateway() {
        //Call Metrics Service and based on metrics return best payment gateway
        return stripePaymentGateway;
    }
}
