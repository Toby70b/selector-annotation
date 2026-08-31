package com.example.payments.model;

import com.example.selector.GenerateSelector;

/** The account being credited. */
@GenerateSelector
public class Account {

    private String accountNumber;
    private String iban;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }
}
