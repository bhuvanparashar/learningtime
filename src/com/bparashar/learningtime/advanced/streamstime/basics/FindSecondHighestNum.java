package com.bparashar.learningtime.advanced.streamstime.basics;

,import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List<Integer> list = Arrays.asList(10, 20, 30, 50, 40, 50);
        Integer secondHighest = list.stream()
                .distinct()  // Remove duplicates to handle cases where the highest number is repeated
                .sorted(Comparator.reverseOrder())  // Sort the list in descending order
                .skip(1)  // Skip the highest number
                .findFirst()  // Get the first element after skipping the highest
                .orElse(null);  // Return null if there is no second highest number

        System.out.println("Second highest number: " + secondHighest);

    }
}