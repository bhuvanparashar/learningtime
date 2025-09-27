package com.bparashar.learningtime.advanced.lambdasandstreamstogether;

import java.util.Arrays;
import java.util.List;

public class TransformingDataWithStreams {
    public static void main(String[] args) {

//          Create a list of names.
//        Use stream() to convert all names to uppercase and print them.

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Duke", "Ether");
        names.stream()
                .map(String :: toUpperCase)
                .forEach(System.out::println);
    }
}
