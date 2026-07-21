package com.online_bank.demo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class TransferRequest {

    Long senderUserId;
    String recipientUserId;
    BigDecimal amount;
    String remarks;
}
