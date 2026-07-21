package com.online_bank.demo.dto;

import com.online_bank.demo.entity.TransactionStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionHistory {

    Long id;

    String recipientName;

    BigDecimal amount;

    String referenceNumber;

    TransactionStatus status;

    String remarks;

    LocalDateTime createdAt;
}
