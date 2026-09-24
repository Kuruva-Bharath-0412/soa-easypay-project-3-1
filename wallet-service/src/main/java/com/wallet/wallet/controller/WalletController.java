package com.wallet.wallet.controller;

import com.wallet.wallet.entity.Wallet;
import com.wallet.wallet.service.WalletService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/create/{userId}")
    public ResponseEntity<Wallet> createWallet(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                walletService.createWallet(userId)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Wallet> getWallet(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                walletService.getWallet(userId)
        );
    }

    @PostMapping("/{userId}/add-money")
    public ResponseEntity<Wallet> addMoney(
            @PathVariable Long userId,
            @RequestParam BigDecimal amount) {

        return ResponseEntity.ok(
                walletService.addMoney(userId, amount)
        );
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transferMoney(
            @RequestParam Long senderId,
            @RequestParam Long receiverId,
            @RequestParam BigDecimal amount) {

        walletService.transferMoney(
                senderId,
                receiverId,
                amount
        );

        return ResponseEntity.ok(
                "Money transferred successfully"
        );
    }
}