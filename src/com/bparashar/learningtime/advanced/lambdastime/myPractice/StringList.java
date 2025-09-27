package com.bparashar.learningtime.advanced.lambdastime.myPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class StringList {
    public static void main(String[] args) {
        List<String> strList = new ArrayList<>(Arrays.asList("bhuvan", "vimal", "pankaj", "kajal", "avneet", "roy", "ria", "suresh"));

        // Filtering numbers greater than 10 and then squaring them
        List<String> result = new ArrayList<>();
        Predicate<String> withMoreLengthThan5 = n -> n.length() >= 5;  // Predicate for filtering
        Function<String, String> convert = n -> n.toUpperCase();  // Function for converting
        for (String n : strList) {
            if (withMoreLengthThan5.test(n)) {  // Filter using Predicate
                result.add(convert.apply(n));  // Apply Function (square)
            }
        }

        // Output the result
        System.out.println(result);  // Should print: [144, 225, 400]
        System.out.println("-----------------");
        converToLower(strList);
        System.out.println("-----------------");
        intGenerator();
        System.out.println("-----------------");
        stringGenerator();
    }
        public static void converToLower(List<String> strList) {
//            List<String> strList = new ArrayList<>(Arrays.asList("Apple", "Banana", "Avocado", "Orange", "Apricot"));
            // Predicate to filter out strings starting with "A"
//            Predicate<String> startsWithA = n -> n.startsWith("A");
            Predicate<String> startsWithA = n -> n.substring(0, 1).equalsIgnoreCase("A");

            Function<String, String> toLowerCase = n -> n.toLowerCase();  // Converting to lowercase

            // Remove strings starting with "A" and print the remaining strings in lowercase
            for (String n : strList) {
                if (!startsWithA.test(n)) {  // Only process strings that don't start with "A"
                    System.out.println(toLowerCase.apply(n));  // Apply the conversion to lowercase and print
                }
            }
        }

    public static void intGenerator() {
        List<Integer> intList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        // Consumer to print the square of each number
        Consumer<Integer> printSquare = n -> System.out.println(n * n);

        // Supplier to generate a random number between 1 and 100
        Supplier<Integer> randomNumber = () -> new Random().nextInt(100) + 1;

        // Applying the Consumer to print the square of each number
        System.out.println("Squares of numbers:");
        for (Integer n : intList) {
            printSquare.accept(n);
        }

        // Using the Supplier to generate and print a random number between 1 and 100
        System.out.println("\nRandom number between 1 and 100: " + randomNumber.get());
    }

        public static void stringGenerator() {
            List<String> strList = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry", "Date", "Elderberry"));

            // Consumer to print the length of each string
            Consumer<String> stringLength = n -> System.out.println(n.length());

            // Supplier to generate a random letter from A to Z
            Supplier<String> returnString = () -> String.valueOf((char) ('A' + new Random().nextInt(26)));

            // Apply the Consumer to print the length of each string
            System.out.println("String lengths:");
            for (String n : strList) {
                stringLength.accept(n);  // Print the length of each string
            }

            // Generate and print a random letter
            System.out.println("\nRandom letter: " + returnString.get());
        }

}

