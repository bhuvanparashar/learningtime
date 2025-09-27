package com.bparashar.learningtime.collections.collectors;

import java.util.*;
import java.util.stream.*;

public class Intro {
    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> wordCounts = words.stream()
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));

        System.out.println(wordCounts);
    }
}
