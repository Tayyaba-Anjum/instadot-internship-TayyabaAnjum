package org.example;

public class Account {

    private String accountNumber;
    private String customerId;
    private double balance;

    public Account(String accountNumber,
                   String customerId,
                   double balance) {

        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}