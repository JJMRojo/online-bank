package com.online_bank.demo.dto;

import com.online_bank.demo.entity.TransactionStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class TransferResponse {

    String recipientUserId;
    String recipientName;
    String referenceNumber;
    BigDecimal amount;
    String remarks;
    TransactionStatus status;
}
