package com.eazybytes.accounts.repository;

import com.eazybytes.accounts.entites.Accounts;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long> {

    Optional<Accounts> findByCustomerId(Long customerId);

    @Transactional
    @Modifying
    void deleteByCustomerId(Long customerId);
}
