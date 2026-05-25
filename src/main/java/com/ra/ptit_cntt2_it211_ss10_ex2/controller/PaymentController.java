package com.ra.ptit_cntt2_it211_ss10_ex2.controller;

import com.ra.ptit_cntt2_it211_ss10_ex2.dto.PaymentRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
    private final IPaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processPayment(request));
    }
}
