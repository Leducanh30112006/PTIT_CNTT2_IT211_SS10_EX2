package com.ra.ptit_cntt2_it211_ss10_ex2.controller;

import com.ra.ptit_cntt2_it211_ss10_ex2.dto.OrderRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final IPaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(paymentService.createOrder(request));
    }
}
