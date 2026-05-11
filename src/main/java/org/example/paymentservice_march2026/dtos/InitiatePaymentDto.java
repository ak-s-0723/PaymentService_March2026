package org.example.paymentservice_march2026.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatePaymentDto {
    Long amount;
    String paymentId;
    String phoneNumber;
    String name;
}
