package com.ra.ptit_cntt2_it211_ss10_ex2.controller;

import com.ra.ptit_cntt2_it211_ss10_ex2.dto.AccountRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final IPaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody AccountRequest request) {
        return ResponseEntity.ok(paymentService.createAccount(request));
    }
}
