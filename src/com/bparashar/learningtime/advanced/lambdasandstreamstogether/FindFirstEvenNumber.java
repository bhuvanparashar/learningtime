package com.bparashar.learningtime.advanced.lambdasandstreamstogether;

import java.util.Arrays;
import java.util.List;

public class FindFirstEvenNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 3, 4, 5, 6, 7, 8);
        Integer firstEven = numbers.stream()
                .filter(n -> n%2 == 0)
                .findFirst()
                .orElse(null);
        System.out.println("First even number: " + firstEven);
    }
}
