package com.bparashar.learningtime.advanced.lambdastime.myPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
public class IntegerList {

        public static void main(String[] args) {
            List<Integer> intList = new ArrayList<>(Arrays.asList(5, 12, 7, 15, 3, 20));

            // Filtering numbers greater than 10 and then squaring them
            List<Integer> result = new ArrayList<>();
            Predicate<Integer> greaterThan10 = n -> n > 10;  // Predicate for filtering
            Function<Integer, Integer> square = n -> n * n;  // Function for squaring

            for (Integer n : intList) {
                if (greaterThan10.test(n)) {  // Filter using Predicate
                    result.add(square.apply(n));  // Apply Function (square)
                }
            }

            // Output the result
            System.out.println(result);  // Should print: [144, 225, 400]
        }
    }
