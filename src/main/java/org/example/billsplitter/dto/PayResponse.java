package org.example.billsplitter.dto;

import lombok.Data;
import org.example.billsplitter.enums.PaymentStatus;

@Data
public class PayResponse {
    private Long orderId;
    private PaymentStatus paymentStatus;
    private double remainingAmount;

    public PayResponse() {
    }
}
