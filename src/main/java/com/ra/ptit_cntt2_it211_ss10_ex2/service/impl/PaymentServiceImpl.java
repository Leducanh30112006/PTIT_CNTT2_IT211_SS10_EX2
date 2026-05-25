package com.ra.ptit_cntt2_it211_ss10_ex2.service.impl;

import com.ra.ptit_cntt2_it211_ss10_ex2.dto.AccountRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.dto.OrderRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.dto.PaymentRequest;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.Order;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.User;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.UserAccount;
import com.ra.ptit_cntt2_it211_ss10_ex2.repository.OrderRepository;
import com.ra.ptit_cntt2_it211_ss10_ex2.repository.UserAccountRepository;
import com.ra.ptit_cntt2_it211_ss10_ex2.repository.UserRepository;
import com.ra.ptit_cntt2_it211_ss10_ex2.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements IPaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public UserAccount createAccount(AccountRequest request) {
        log.info("Bắt đầu khởi tạo tài khoản cho UserId: {} với số dư: {}", request.getUserId(), request.getBalance());
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng với ID: " + request.getUserId()));

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();
        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public Order createOrder(OrderRequest request) {
        log.info("Bắt đầu tạo đơn hàng PENDING cho UserId: {}, Tổng tiền: {}", request.getUserId(), request.getTotalAmount());
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng với ID: " + request.getUserId()));

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();
        return orderRepository.save(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order processPayment(PaymentRequest request) {
        log.info("Hệ thống tiếp nhận xử lý thanh toán: OrderId: {}, UserId: {}, Số tiền: {}", 
                request.getOrderId(), request.getUserId(), request.getAmount());

        try {
            if (request.getAmount() != null && request.getAmount() == 9999.0) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(request.getOrderId()).orElse(null);
            if (order == null) {
                log.warn("Thanh toán thất bại [WARN]: Không tìm thấy Đơn hàng với ID: {}", request.getOrderId());
                throw new IllegalArgumentException("Đơn hàng không tồn tại");
            }

            UserAccount account = accountRepository.findByUserId(request.getUserId()).orElse(null);
            if (account == null) {
                log.warn("Thanh toán thất bại [WARN]: Không tìm thấy Tài khoản của Người dùng ID: {}", request.getUserId());
                throw new IllegalArgumentException("Tài khoản người dùng không tồn tại");
            }

            if (!order.getUser().getId().equals(request.getUserId())) {
                log.warn("Thanh toán thất bại [WARN]: Trộm đơn! Người dùng ID: {} cố tình thanh toán cho Đơn hàng ID: {} của người khác", 
                        request.getUserId(), order.getId());
                throw new IllegalArgumentException("Bạn không có quyền thanh toán cho đơn hàng của người khác");
            }

            if ("PAID".equalsIgnoreCase(order.getStatus())) {
                log.warn("Thanh toán thất bại [WARN]: Đơn hàng ID: {} đã được trả tiền trước đó. Không cho phép thanh toán trùng.", order.getId());
                throw new IllegalArgumentException("Đơn hàng đã được thanh toán từ trước");
            }

            if (account.getBalance() < request.getAmount()) {
                log.warn("Thanh toán thất bại [WARN]: Tài khoản User: {} không đủ số dư. Hiện tại: {}, Yêu cầu trừ: {}", 
                        request.getUserId(), account.getBalance(), request.getAmount());
                throw new IllegalArgumentException("Số dư tài khoản không đủ");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            accountRepository.save(account);

            order.setStatus("PAID");
            Order updatedOrder = orderRepository.save(order);

            log.info("Thanh toán thành công [INFO]: Đơn hàng ID: {} đã chuyển sang PAID. Số dư mới của User {}: {}", 
                    order.getId(), request.getUserId(), account.getBalance());

            return updatedOrder;

        } catch (RuntimeException e) {
            if ("Đứt kết nối DB".equals(e.getMessage())) {
                log.error("HỆ THỐNG GẶP SỰ CỐ CỐT LÕI [ERROR]: Không thể thực thi giao dịch thanh toán cho Order ID: {}. Chi tiết lỗi hệ thống:", 
                        request.getOrderId(), e);
            }
            throw e; 
        }
    }
}
