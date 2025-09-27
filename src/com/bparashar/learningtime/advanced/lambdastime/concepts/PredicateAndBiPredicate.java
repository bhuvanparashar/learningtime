package com.bparashar.learningtime.advanced.lambdastime.concepts;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

public class PredicateAndBiPredicate {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of("alpha", "ape", "alphonsie", "amex", "bravo",
                "charlie", "delta"));

        // Printing original list
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("------------");

        // Removing element using Predicate (single input)
        list.removeIf(s -> s.equalsIgnoreCase("bravo"));
        list.forEach(s -> System.out.println(s));
        System.out.println("------------");

        // Adding more elements
        list.addAll(List.of("echo", "easy", "earnest"));
        list.forEach(s -> System.out.println(s));
        System.out.println("------------");

        // Removing elements that start with "ea"
        list.removeIf(s -> s.startsWith("ea"));
        list.forEach(s -> System.out.println(s));
        System.out.println("------------");

        // ***** BiPredicate Example *****
        BiPredicate<String, Integer> biPredicate = (str, length) -> str.startsWith("a") && str.length() > length;

        // Using the BiPredicate to check elements
        for (String s : list) {
            if (biPredicate.test(s, 4)) {
                System.out.println("BiPredicate matched: " + s);
            }
        }
        System.out.println("------------");
        list.forEach(s -> System.out.println(s));
    }
}

