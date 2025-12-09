package org.example.billsplitter.controller;

import lombok.RequiredArgsConstructor;
import org.example.billsplitter.dto.OrderRequest;
import org.example.billsplitter.dto.OrderResponse;
import org.example.billsplitter.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }


    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }
}
