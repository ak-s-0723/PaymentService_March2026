package org.example.paymentservice_march2026.paymentgateways;

public interface IPaymentGateway {
    String getPaymentLink(Long amount, String paymentId, String phoneNumber, String name);
}
