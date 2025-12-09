package org.example.billsplitter.dto;

import lombok.Data;
import org.example.billsplitter.enums.OrderType;
import org.example.billsplitter.enums.PaymentStatus;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class OrderResponse {
    private Long id;
    private LocalDateTime createdAt;
    private String waiter;
    private OrderType orderType;
    private PaymentStatus paymentStatus;
    private Map<String, Double> amountPerClient;
}