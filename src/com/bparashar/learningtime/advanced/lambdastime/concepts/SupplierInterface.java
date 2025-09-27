package com.bparashar.learningtime.advanced.lambdastime.concepts;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierInterface {
    public static void main(String[] args) {

        String[] names = {"Ann", "Bob", "Carol", "David", "Ed", "Fred"};
        String[] randomList = randomlySelectedValues(15, names,
                () -> new Random().nextInt(0, names.length));
        System.out.println(Arrays.toString(randomList));
        System.out.println("---------------------");
        //Other implementations

        // Supplier to generate a random number between 1 and 100
        Supplier<Integer> randomNumberSupplier = () -> new Random().nextInt(100) + 1;

        // Calling get() to generate values
        System.out.println("Random Number 1: " + randomNumberSupplier.get());
        System.out.println("Random Number 2: " + randomNumberSupplier.get());
        System.out.println("Random Number 3: " + randomNumberSupplier.get());
        System.out.println("---------------------");

        Supplier<String> dateTimeSupplier = () -> LocalDateTime.now().toString();
        System.out.println("Current Date and Time: " + dateTimeSupplier.get());
        System.out.println("---------------------");

        Supplier<String> defaultMessage = () -> "No data available";
        System.out.println(defaultMessage.get()); // Output: No data available
    }

    public static String[] randomlySelectedValues (int count,
                                                   String [] values,
                                                   Supplier<Integer> s) {
        String[] selectedValues = new String[count];
        for (int i=0; i<count; i++) {
            selectedValues[i] = values[s.get()]; //setting each element in my new array, to a corresponding element from the array passed to this method
        }
        return selectedValues;
    }
}

