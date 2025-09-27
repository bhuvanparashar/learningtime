package com.bparashar.learningtime.advanced.lambdasandstreamstogether;

import java.util.Arrays;
import java.util.List;

public class SortingAListWithLambda {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("banana", "apple", "cherry", "date");
        words.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println(words);
    }
}
