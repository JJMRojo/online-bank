package com.online_bank.demo.exceptions;


public class FriendNotFoundException extends Exception {

    public FriendNotFoundException(String externalUserId) {
        super("Friend not found with external ID: " + externalUserId);
    }
}
