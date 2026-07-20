package com.online_bank.demo.controller;

import com.online_bank.demo.dto.ExternalUserResponse;
import com.online_bank.demo.dto.TransferRequest;
import com.online_bank.demo.dto.WalletBalanceResponse;
import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.service.BankingTransactionServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/online-bank")
@RequiredArgsConstructor
public class BankingTransactionController {

    private final BankingTransactionServiceImpl bankingTransactionService;

    @GetMapping("/wallet/balance")
    public ResponseEntity<WalletBalanceResponse> getWalletBalanceById(@RequestHeader("X-User-Id") String externalUserId) {
        return ResponseEntity.ok(bankingTransactionService.getWalletBalance(externalUserId));
    }

    @GetMapping("/wallet/friends-list")
    public ResponseEntity<ExternalUserResponse> getFriendsList(@RequestHeader("X-User-Id") String externalUserId) {
        return ResponseEntity.ok(bankingTransactionService.getFriendsList(externalUserId));
    }

    @PostMapping("/wallet/transfer")
    public ResponseEntity<Transaction> processTransfer(@RequestHeader("X-User-Id") String externalUserId, @RequestBody TransferRequest request) {
        request.setSenderUserId(externalUserId);
        Transaction transaction = bankingTransactionService.processTransfer(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(transaction);
    }
}
