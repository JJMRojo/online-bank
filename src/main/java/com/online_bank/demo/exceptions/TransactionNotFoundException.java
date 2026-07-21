package com.online_bank.demo.exceptions;


public class TransactionNotFoundException extends RuntimeException {

    public TransactionNotFoundException(String referenceNumber) {
        super("Transaction not found with reference number: " + referenceNumber);
    }
}
