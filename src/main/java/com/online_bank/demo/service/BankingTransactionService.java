package com.online_bank.demo.service;

import com.online_bank.demo.dto.ExternalUserResponse;
import com.online_bank.demo.dto.TransferRequest;
import com.online_bank.demo.dto.WalletBalanceResponse;
import com.online_bank.demo.entity.Transaction;

public interface BankingTransactionService {

    WalletBalanceResponse getWalletBalance(String externalUserId);

    ExternalUserResponse getFriendsList(String externalUserId);

    Transaction processTransfer(TransferRequest request);



}
