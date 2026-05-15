package com.example.canteenwallet.repository;

import com.example.canteenwallet.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionHistoryRepository
        extends JpaRepository<TransactionHistory, Long> {

    // 1. Method Query + Paging
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    // 2. Custom Query HQL
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(BigDecimal amount);
}