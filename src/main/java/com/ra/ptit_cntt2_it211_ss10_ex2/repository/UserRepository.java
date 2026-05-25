package com.ra.ptit_cntt2_it211_ss10_ex2.repository;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
