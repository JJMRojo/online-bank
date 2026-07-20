package com.online_bank.demo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class WalletBalanceResponse {

    String userFullName;

    BigDecimal balance;
}
