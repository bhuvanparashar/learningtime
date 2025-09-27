package com.bparashar.learningtime.advanced.streamstime.streamsTest;

public class Transaction {
    String userId;
    double amount;
    String month;

    public Transaction(String userId, double amount, String month) {
        this.userId = userId;
        this.amount = amount;
        this.month = month;
    }

    public String getUserId() { return userId; }
    public double getAmount() { return amount; }
    public String getMonth() { return month; }
}
