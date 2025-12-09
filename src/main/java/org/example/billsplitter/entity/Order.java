package org.example.billsplitter.entity;

import jakarta.persistence.*;
import lombok.Data;

import org.example.billsplitter.enums.OrderType;
import org.example.billsplitter.enums.PaymentStatus;



import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String waiter;

    @Enumerated(EnumType.STRING)
    private OrderType orderType;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus=PaymentStatus.UNPAID;

    @Convert(converter = StringListConverter.class)
    @ElementCollection
    @CollectionTable(name = "client_order_items", joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyColumn(name = "client_name")
    @Column(name = "food_items", columnDefinition = "TEXT")
    private Map<String, List<String>> itemsByClient = new HashMap<>();

    private double commissionPercentage;


    @ElementCollection
    @CollectionTable(name = "order_payments", joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyColumn(name = "client_name")
    @Column(name = "amount_paid")
    private Map<String, Double> amountPaidByClient = new HashMap<>();

    @ElementCollection
    @CollectionTable(name = "order_totals", joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyColumn(name = "client_name")
    @Column(name = "total_amount")
    private Map<String, Double> totalAmountByClient = new HashMap<>();
}