package com.bparashar.learningtime.advanced.lambdastime.challenges;

import java.util.Arrays;
import java.util.function.Consumer;

public class ConvertingAnonymousClassIntoLambdaExp {
    public static void main(String[] args) {

        //class given to convert
        Consumer<String> printWords = new Consumer<String>() {
            @Override
            public void accept (String sentence) {
                String[] parts = sentence.split(" ");
                for (String part : parts) {
                    System.out.println(part);
                }
            }
        };

        //converted into Lambda Exp
        Consumer<String> printWordsLambda = sentence -> {
            String[] parts = sentence.split(" ");
            for (String part : parts) {
                System.out.println(part);
            }
        };

        printWords.accept("Let's split this up to in an Array.");
        System.out.println("-------------");
        printWordsLambda.accept("Let's split this up to in an Array.");
        System.out.println("-------------");

        Consumer<String> printWordsUsingForEach = sentence -> {
            String[] parts = sentence.split(" ");
            Arrays.asList(parts).forEach(s -> System.out.println(s));
        };

        printWordsUsingForEach.accept("Let's split this us to using Nested Lambda Expression.");

        System.out.println("-------------");

        Consumer<String> printWordsMoreConcise = sentence ->
            Arrays.asList(sentence.split(" ")).forEach(s -> System.out.println(s));

        printWordsMoreConcise.accept("Let's split this us to using Single Line Lambda Expression.");
    }
}
