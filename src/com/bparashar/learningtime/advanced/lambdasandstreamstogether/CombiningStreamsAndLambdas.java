package com.bparashar.learningtime.advanced.lambdasandstreamstogether;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CombiningStreamsAndLambdas {
    public static void main(String[] args) {
//        Create a list of integers.
//        Use Streams to sum all the values in the list

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        int sum = numbers.stream()
                         .mapToInt(Integer::intValue)
                         .sum();
        System.out.println("Sum: " +sum);

//        Create a list of numbers and then use a stream to collect all the odd numbers into a new list.

        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> oddNumbers = numbers2.stream()
                                            .filter(n -> n % 2!=0)
                                            .collect(Collectors.toList());

        System.out.println(oddNumbers);
    }
}
