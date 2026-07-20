package com.online_bank.demo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class TransferRequest {

    String senderUserId;
    String recipientUserId;
    BigDecimal amount;
    String remarks;
}
