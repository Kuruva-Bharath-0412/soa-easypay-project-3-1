package com.wallet.wallet.service;

import com.wallet.wallet.entity.Wallet;
import com.wallet.wallet.repository.WalletRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Wallet createWallet(Long userId) {

        if (walletRepository.findByUserId(userId).isPresent()) {
            throw new RuntimeException("Wallet already exists");
        }

        Wallet wallet = new Wallet(userId, BigDecimal.ZERO);

        return walletRepository.save(wallet);
    }

    public Wallet getWallet(Long userId) {

        return walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    @Transactional
    public Wallet addMoney(Long userId, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Wallet wallet = getWallet(userId);

        wallet.setBalance(
                wallet.getBalance().add(amount)
        );

        return walletRepository.save(wallet);
    }

    @Transactional
    public void transferMoney(
            Long senderId,
            Long receiverId,
            BigDecimal amount) {

        if (senderId.equals(receiverId)) {
            throw new RuntimeException(
                    "Sender and receiver cannot be the same"
            );
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Amount must be greater than zero"
            );
        }

        Wallet sender = getWallet(senderId);
        Wallet receiver = getWallet(receiverId);

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException(
                    "Insufficient balance"
            );
        }

        sender.setBalance(
                sender.getBalance().subtract(amount)
        );

        receiver.setBalance(
                receiver.getBalance().add(amount)
        );

        walletRepository.save(sender);
        walletRepository.save(receiver);
    }
}