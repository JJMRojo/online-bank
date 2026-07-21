package com.online_bank.demo.service;

import com.online_bank.demo.dto.ExternalUserResponse;
import com.online_bank.demo.dto.TransactionHistory;
import com.online_bank.demo.dto.TransferRequest;
import com.online_bank.demo.dto.WalletBalanceResponse;
import com.online_bank.demo.entity.Transaction;

import java.util.List;

public interface BankingTransactionService {

    WalletBalanceResponse getWalletBalance(Long externalUserId);

    ExternalUserResponse getFriendsList(Long externalUserId);

    Transaction processTransfer(TransferRequest request);

    Transaction getTransactionDetails(String referenceNumber, Long externalUserId);

    List<TransactionHistory> getTransactionHistory(Long externalUserId);



}
