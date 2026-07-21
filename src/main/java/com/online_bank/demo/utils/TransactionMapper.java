package com.online_bank.demo.utils;

import com.online_bank.demo.dto.TransactionHistory;
import com.online_bank.demo.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionHistory toHistory(Transaction transaction) {
        return TransactionHistory.builder()
                .id(transaction.getId())
                .recipientName(transaction.getRecipientName())
                .amount(transaction.getAmount())
                .referenceNumber(transaction.getReferenceNumber())
                .status(transaction.getStatus())
                .remarks(transaction.getRemarks())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
