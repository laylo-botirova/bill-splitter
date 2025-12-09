package org.example.billsplitter.dto;

import lombok.Data;
import org.example.billsplitter.enums.OrderType;

import java.util.List;
import java.util.Map;
@Data
public class OrderRequest{
        private String waiter;
        private OrderType orderType;
        private double commissionPercentage;
        private Map<String, List<String>> itemsByClient;

        public OrderRequest() {
}}