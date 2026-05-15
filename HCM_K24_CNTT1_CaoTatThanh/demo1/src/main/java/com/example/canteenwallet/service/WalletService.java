package com.example.canteenwallet.service;

import com.example.canteenwallet.entity.Wallet;
import com.example.canteenwallet.repository.WalletRepository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {

    private WalletRepository walletRepository;

    // CHUYỂN TIỀN
    @Transactional
    public void transferMoney(
            Long fromWalletId,
            Long toWalletId,
            BigDecimal amount
    ) {

        // Lấy ví A
        Wallet fromWallet = walletRepository
                .findById(fromWalletId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy ví A"));

        // Lấy ví B
        Wallet toWallet = walletRepository
                .findById(toWalletId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy ví B"));

        // Trừ tiền ví A
        fromWallet.setBalance(
                fromWallet.getBalance().subtract(amount)
        );

        walletRepository.save(fromWallet);

        // GIẢ LẬP LỖI
        if (true) {
            throw new RuntimeException("Hệ thống lỗi giữa chừng!");
        }

        // Cộng tiền ví B
        toWallet.setBalance(
                toWallet.getBalance().add(amount)
        );

        walletRepository.save(toWallet);
    }

    // GHI LOG ĐỘC LẬP
    @Transactional( propagation = Propagation.REQUIRES_NEW )
    public void saveSystemLog(String message) {

        System.out.println("LOG: " + message);
    }
}