package com.bparashar.learningtime.advanced.lambdasandstreamstogether;

import java.util.*;
import java.util.stream.Collectors;

public class StreamInterviewProblem {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> result = numbers.stream().
                filter(n -> n % 2 != 0). //to
                map(n -> n*n). //to transform
                sorted().
                collect(Collectors.toList());
        System.out.println(result);
    }

    //First non-repeated character
    char firstNonRepeated(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("Input string is empty or null");
        }

        Map<Character, Integer> count = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        return count.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .findFirst()
                .map(Map.Entry::getKey) // If present, return the character
                .orElseThrow(() -> new NoSuchElementException("No non-repeated character found")); // Throw exception if none
    }

    //Check Palindrome
    boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) if (s.charAt(i++) != s.charAt(j--)) return false;
        return true;
    }

}
