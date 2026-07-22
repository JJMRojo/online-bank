package com.online_bank.demo.controller;

import com.online_bank.demo.dto.*;
import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.exceptions.DailyLimitExceededException;
import com.online_bank.demo.exceptions.FriendNotFoundException;
import com.online_bank.demo.service.BankingTransactionServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/online-bank")
@RequiredArgsConstructor
public class BankingTransactionController {

    private final BankingTransactionServiceImpl bankingTransactionService;

    @GetMapping("/wallet/balance")
    public ResponseEntity<WalletBalanceResponse> getWalletBalanceById(@RequestHeader("X-User-Id") Long externalUserId) {
        return ResponseEntity.ok(bankingTransactionService.getWalletBalance(externalUserId));
    }

    @GetMapping("/wallet/friends-list")
    public ResponseEntity<ExternalUserResponse> getFriendsList(@RequestHeader("X-User-Id") Long externalUserId) {
        return ResponseEntity.ok(bankingTransactionService.getFriendsList(externalUserId));
    }

    @GetMapping("/wallet/transactions")
    public ResponseEntity<List<TransactionHistory>> getTransactionHistory(@RequestHeader("X-User-Id") Long externalUserId) {
        return ResponseEntity.ok(bankingTransactionService.getTransactionHistory(externalUserId));
    }

    @GetMapping("/wallet/transactions/{referenceNumber}")
    public ResponseEntity<Transaction> getTransactionHistory(@RequestHeader("X-User-Id") Long externalUserId, @PathVariable String referenceNumber) {
        return ResponseEntity.ok(bankingTransactionService.getTransactionDetails(referenceNumber, externalUserId));
    }

    @PostMapping("/wallet/transfer")
    public ResponseEntity<TransferResponse> processTransfer(@RequestHeader("X-User-Id") Long externalUserId, @RequestBody TransferRequest request) throws FriendNotFoundException, DailyLimitExceededException {
        request.setSenderUserId(externalUserId);
        TransferResponse response = bankingTransactionService.processTransfer(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
