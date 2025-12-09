package org.example.billsplitter.service;

import lombok.RequiredArgsConstructor;
import org.example.billsplitter.dto.OrderRequest;
import org.example.billsplitter.dto.OrderResponse;
import org.example.billsplitter.entity.Item;
import org.example.billsplitter.entity.Order;
import org.example.billsplitter.exception.OrderNotFoundException;
import org.example.billsplitter.exception.PriceNotFoundException;
import org.example.billsplitter.repository.ItemRepository;
import org.example.billsplitter.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ItemRepository itemRepository;

    public OrderResponse createOrder(OrderRequest request) {
        Order order = new Order();
        order.setWaiter(request.getWaiter());
        order.setOrderType(request.getOrderType());
        order.setCommissionPercentage(request.getCommissionPercentage());
        order.setItemsByClient(request.getItemsByClient());


        orderRepository.save(order);

        return calculateTotals(order);
    }

    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        return calculateTotals(order);
    }

    private OrderResponse calculateTotals(Order order) {
        Map<String, Double> amountPerClient = new java.util.HashMap<>();
        for (String client : order.getItemsByClient().keySet()) {
            double total = 0;

            for (String itemName : order.getItemsByClient().get(client)) {
                Item item = itemRepository.findByName(itemName)
                        .orElseThrow(() -> new PriceNotFoundException(itemName));

                total += item.getPrice().doubleValue();
            }
            total += total * (order.getCommissionPercentage() / 100);

            amountPerClient.put(client, total);
        }
        order.setTotalAmountByClient(amountPerClient);
        orderRepository.save(order);

        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setWaiter(order.getWaiter());
        response.setOrderType(order.getOrderType());
        response.setPaymentStatus(order.getPaymentStatus());
        response.setAmountPerClient(amountPerClient);
        response.setCreatedAt(java.time.LocalDateTime.now());

        return response;

    }
}
