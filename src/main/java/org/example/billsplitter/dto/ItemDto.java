package org.example.billsplitter.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemDto {
    private String name;
    private BigDecimal price;
}

