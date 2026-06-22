package org.example;

public class Transaction {

    private String transactionId;
    private String accountNumber;
    private String type;
    private double amount;
    private String targetAccount;

    public Transaction(String transactionId,
                       String accountNumber,
                       String type,
                       double amount,
                       String targetAccount) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.targetAccount = targetAccount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getTargetAccount() {
        return targetAccount;
    }
}
