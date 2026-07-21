package com.online_bank.demo.exceptions;


public class DailyLimitExceededException extends RuntimeException {

    public DailyLimitExceededException(Long externalUserId) {
        super("Daily Transfer Limit Exceeded for User: " + externalUserId);
    }
}
