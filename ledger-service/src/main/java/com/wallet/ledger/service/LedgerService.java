package com.wallet.ledger.service;

import com.wallet.ledger.entity.LedgerEntry;
import com.wallet.ledger.repository.LedgerRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LedgerService {

    private final LedgerRepository ledgerRepository;

    public LedgerService(LedgerRepository ledgerRepository) {
        this.ledgerRepository = ledgerRepository;
    }

    public LedgerEntry createEntry(
            Long transactionId,
            Long userId,
            String entryType,
            BigDecimal amount) {

        LedgerEntry entry = new LedgerEntry();

        entry.setTransactionId(transactionId);
        entry.setUserId(userId);
        entry.setEntryType(entryType);
        entry.setAmount(amount);
        entry.setCreatedAt(LocalDateTime.now());

        return ledgerRepository.save(entry);
    }

    public List<LedgerEntry> getUserLedger(Long userId) {

        return ledgerRepository.findByUserId(userId);
    }

    public List<LedgerEntry> getTransactionLedger(Long transactionId) {

        return ledgerRepository.findByTransactionId(transactionId);
    }
}