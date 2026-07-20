package com.online_bank.demo.exceptions;


public class DailyLimitExceededException extends RuntimeException {

    public DailyLimitExceededException(String externalUserId) {
        super("Daily Transfer Limit Exceeded for " + externalUserId);
    }
}
