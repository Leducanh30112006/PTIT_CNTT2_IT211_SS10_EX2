package com.ra.ptit_cntt2_it211_ss10_ex2.repository;
import com.ra.ptit_cntt2_it211_ss10_ex2.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}
