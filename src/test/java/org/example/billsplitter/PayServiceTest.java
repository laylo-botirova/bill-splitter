package org.example.billsplitter;

import org.example.billsplitter.dto.PayRequest;
import org.example.billsplitter.service.PayService;
import org.example.billsplitter.dto.PayResponse;
import org.example.billsplitter.entity.Order;
import org.example.billsplitter.enums.PaymentStatus;
import org.example.billsplitter.exception.OrderNotFoundException;
import org.example.billsplitter.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PayServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private PayService payService;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {

        Map<String, Double> totalAmountByClient = Map.of(
                "Alice", 13.20,
                "Bob", 11.00
        );

        sampleOrder = new Order();
        sampleOrder.setId(1L);
        sampleOrder.setTotalAmountByClient(totalAmountByClient);
        sampleOrder.setAmountPaidByClient(new HashMap<>()); // Start with no payments
        sampleOrder.setPaymentStatus(PaymentStatus.UNPAID);
    }

    @Test
    void pay_shouldHandlePartialPayment() {

        Long orderId = 1L;
        PayRequest request = new PayRequest();
        request.setOrderId(orderId);
        request.setClientName("Anne");
        request.setAmount(5.00);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(sampleOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(sampleOrder);


        PayResponse response = payService.pay(request);


        double expectedRemaining = 13.20 - 5.00;
        assertEquals(orderId, response.getOrderId());
        assertEquals(PaymentStatus.UNPAID, response.getPaymentStatus());
        assertEquals(expectedRemaining, response.getRemainingAmount(), 0.001);
        assertEquals(5.00, sampleOrder.getAmountPaidByClient().get("Anne"));
        verify(orderRepository, times(1)).save(sampleOrder);
    }

    @Test
    void pay_shouldHandleFullPaymentByOneClient() {

        Long orderId = 1L;
        PayRequest request = new PayRequest();
        request.setOrderId(orderId);
        request.setClientName("Anne");
        request.setAmount(13.20);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(sampleOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(sampleOrder);


        PayResponse response = payService.pay(request);


        assertEquals(0.0, response.getRemainingAmount(), 0.001);
        assertEquals(PaymentStatus.UNPAID, response.getPaymentStatus());
        assertEquals(13.20, sampleOrder.getAmountPaidByClient().get("Alice"));
    }

    @Test
    void pay_shouldUpdateStatusToPAIDWhenAllClientsPay() {

        Long orderId = 1L;

        sampleOrder.getAmountPaidByClient().put("Alice", 13.20);

        PayRequest request = new PayRequest();
        request.setOrderId(orderId);
        request.setClientName("Bob");
        request.setAmount(11.00);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(sampleOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(sampleOrder);


        PayResponse response = payService.pay(request);


        assertEquals(0.0, response.getRemainingAmount(), 0.001);
        assertEquals(PaymentStatus.PAID, response.getPaymentStatus()); // Now PAID
        assertEquals(11.00, sampleOrder.getAmountPaidByClient().get("Bob"));
    }

    @Test
    void pay_shouldThrowOrderNotFoundException() {

        Long orderId = 99L;
        PayRequest request = new PayRequest();
        request.setOrderId(orderId);

        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());


        assertThrows(OrderNotFoundException.class, () -> payService.pay(request));
    }

    @Test
    void pay_shouldThrowRuntimeExceptionForInvalidClient() {

        Long orderId = 1L;
        PayRequest request = new PayRequest();
        request.setOrderId(orderId);
        request.setClientName("Charlie");
        request.setAmount(10.0);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(sampleOrder));


        RuntimeException exception = assertThrows(RuntimeException.class, () -> payService.pay(request));
        assertTrue(exception.getMessage().contains("Client does not exist in this order: Charlie"));
    }
}