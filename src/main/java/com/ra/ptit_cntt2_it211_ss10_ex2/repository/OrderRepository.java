package com.ra.ptit_cntt2_it211_ss10_ex2.repository;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
