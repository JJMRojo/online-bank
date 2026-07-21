package com.online_bank.demo.service;

import com.online_bank.demo.dto.*;
import com.online_bank.demo.entity.Transaction;

import java.util.List;

public interface BankingTransactionService {

    WalletBalanceResponse getWalletBalance(Long externalUserId);

    ExternalUserResponse getFriendsList(Long externalUserId);

    TransferResponse processTransfer(TransferRequest request);

    Transaction getTransactionDetails(String referenceNumber, Long externalUserId);

    List<TransactionHistory> getTransactionHistory(Long externalUserId);



}
