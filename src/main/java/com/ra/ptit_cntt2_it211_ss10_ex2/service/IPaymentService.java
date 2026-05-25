package com.ra.ptit_cntt2_it211_ss10_ex2.service;

import com.ra.ptit_cntt2_it211_ss10_ex2.dto.AccountRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.dto.OrderRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.dto.PaymentRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.Order;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.UserAccount;

public interface IPaymentService {
    UserAccount createAccount(AccountRequest request);
    Order createOrder(OrderRequest request);
    Order processPayment(PaymentRequest request);
}
