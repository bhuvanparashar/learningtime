package com.bparashar.learningtime.advanced.lambdastime.challenges;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ConvertingMethodIntoLambdaExp {

    public static String everySecondChar(String source) {
        StringBuilder returnVal = new StringBuilder();
        for (int i = 0; i < source.length(); i++) {
            if (i % 2 == 1) {
                returnVal.append(source.charAt(i));
            }
        }
        return returnVal.toString();
    }

    public static void main(String[] args) {
        String myString = "Bhuvan";

        UnaryOperator<String> everySecondChar = source -> {
//        Function<String, String> everySecondChar = source -> {
            StringBuilder returnVal = new StringBuilder();
            for (int i = 0; i < source.length(); i++) {
                if (i % 2 == 1) {
                    returnVal.append(source.charAt(i));
                }
            }
            return returnVal.toString();
        };

        System.out.println(everySecondChar.apply("1234567890"));
        System.out.println("----------");
        String result = everySecondCharacter(everySecondChar, "1234567890");
        System.out.println(result);
        System.out.println("----------");
        System.out.println(everySecondCharacterUsingUnary(everySecondChar, "1234567890"));
    }

    public static String everySecondCharacter(Function<String, String> func,
                                              String source) {
        return func.apply(source);
    }

    public static <T> T everySecondCharacterUsingUnary(UnaryOperator<T> t, T value1) {
        return t.apply(value1);
    }
}
