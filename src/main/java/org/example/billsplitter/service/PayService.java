package org.example.billsplitter.service;


import lombok.RequiredArgsConstructor;
import org.example.billsplitter.dto.PayRequest;
import org.example.billsplitter.dto.PayResponse;
import org.example.billsplitter.entity.Order;
import org.example.billsplitter.enums.PaymentStatus;
import org.example.billsplitter.exception.OrderNotFoundException;
import org.example.billsplitter.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayService {
    private final OrderRepository orderRepository;

    public PayResponse pay(PayRequest request) {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException(request.getOrderId()));

        String client = request.getClientName();

        if (!order.getTotalAmountByClient().containsKey(client)) {
            throw new RuntimeException("Client does not exist in this order: " + client);
        }

        double clientTotal = order.getTotalAmountByClient().get(client);
        double alreadyPaid = order.getAmountPaidByClient().getOrDefault(client, 0.0);

        double newPaid = alreadyPaid + request.getAmount();

        //save payment
        order.getAmountPaidByClient().put(client, newPaid);


        // client fully paid check
        double remaining = clientTotal - newPaid;

        // all clients paid check
        boolean allPaid = order.getTotalAmountByClient().entrySet()
                .stream()
                .allMatch(e ->
                        order.getAmountPaidByClient().getOrDefault(e.getKey(), 0.0)
                                >= e.getValue()
                );

        if (allPaid)
            order.setPaymentStatus(PaymentStatus.PAID);

        orderRepository.save(order);

        //response
        PayResponse response = new PayResponse();
        response.setOrderId(order.getId());
        response.setPaymentStatus(order.getPaymentStatus());
        response.setRemainingAmount(remaining);

        return response;
    }
}
