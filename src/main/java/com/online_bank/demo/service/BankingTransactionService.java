package com.online_bank.demo.service;

import com.online_bank.demo.dto.*;
import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.exceptions.DailyLimitExceededException;
import com.online_bank.demo.exceptions.FriendNotFoundException;

import java.util.List;

public interface BankingTransactionService {

    WalletBalanceResponse getWalletBalance(Long externalUserId);

    ExternalUserResponse getFriendsList(Long externalUserId);

    TransferResponse processTransfer(TransferRequest request) throws FriendNotFoundException, DailyLimitExceededException;

    Transaction getTransactionDetails(String referenceNumber, Long externalUserId);

    List<TransactionHistory> getTransactionHistory(Long externalUserId);



}
