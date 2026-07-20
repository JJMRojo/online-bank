package com.online_bank.demo.exceptions;


public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String externalUserId) {
        super("User not found with external ID: " + externalUserId);
    }
}
