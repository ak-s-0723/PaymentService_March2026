package org.example.paymentservice_march2026.services;

import org.example.paymentservice_march2026.paymentgateways.IPaymentGateway;
import org.example.paymentservice_march2026.paymentgateways.PaymentGatewayChooserStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentGatewayChooserStrategy paymentGatewayChooserStrategy;

    public String getPaymentLink(Long amount, String paymentId, String phoneNumber, String name) {
        IPaymentGateway paymentGateway = paymentGatewayChooserStrategy.getBestPerformingPaymentGateway();
        return paymentGateway.getPaymentLink(amount, paymentId, phoneNumber, name);

    }
}
