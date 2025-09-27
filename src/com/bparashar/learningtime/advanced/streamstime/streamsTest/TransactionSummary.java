package com.bparashar.learningtime.advanced.streamstime.streamsTest;

import java.util.*;
import java.util.stream.Collectors;

public class TransactionSummary {
    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction("U001", 100.0, "Jan"),
                new Transaction("U001", 200.0, "Jan"),
                new Transaction("U002", 150.0, "Feb"),
                new Transaction("U001", 300.0, "Mar")
        );

        Map<String, List<Transaction>> grouped = transactions.stream()
                .collect(Collectors.groupingBy(tx -> tx.getUserId() + "-" + tx.getMonth()));
        //first used groupingBy method and used the composite key in form of Lambda expression.
        //then used for each loop to traverse the stream
        //stored userId and month in different values
        //calculated the amount by converting into mapToDouble and then calculating the sum.
        //stored the count

        for (Map.Entry<String, List<Transaction>> entry : grouped.entrySet()) {
            String[] parts = entry.getKey().split("-");
            String userId = parts[0];
            String month = parts[1];
            double total = entry.getValue().stream().mapToDouble(Transaction::getAmount).sum();
            int count = entry.getValue().size();

            System.out.println("User: " + userId + ", Month: " + month +
                    ", Total: " + total + ", Count: " + count);
        }
    }
}
