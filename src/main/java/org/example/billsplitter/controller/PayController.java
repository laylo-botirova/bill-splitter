package org.example.billsplitter.controller;

import lombok.RequiredArgsConstructor;
import org.example.billsplitter.dto.PayRequest;
import org.example.billsplitter.dto.PayResponse;
import org.example.billsplitter.service.PayService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pay")
@RequiredArgsConstructor

public class PayController {
    private final PayService payService;

    @PostMapping
    public PayResponse pay(@RequestBody PayRequest request) {
        return payService.pay(request);
    }
}
