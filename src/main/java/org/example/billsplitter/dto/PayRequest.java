package org.example.billsplitter.dto;

import lombok.Data;

@Data
public class PayRequest {
    private Long orderId;
    private String clientName;
    private double amount;

    public PayRequest() {
    }


}
