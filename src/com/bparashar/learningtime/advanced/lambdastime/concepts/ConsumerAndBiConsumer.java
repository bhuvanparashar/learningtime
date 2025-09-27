package com.bparashar.learningtime.advanced.lambdastime.concepts;

import java.util.Arrays;
import java.util.function.BiConsumer;

//In this class the implementation of two Func Interfaces is being shown and those are Consumer and BiConsumer
public class ConsumerAndBiConsumer {
        public static void main(String[] args) {
            var coords = Arrays.asList(
                    new double[] {47.2160, -95.2348},
                    new double[] {29.1566, -89.2495},
                    new double[] {35.1556, -90.6059}
            );
//            coords.forEach(s -> System.out.println(Arrays.toString(s)));

            //Assigning LEX to a Local variable
            BiConsumer<Double, Double> p1 = (lat, lng) -> System.out.printf("[lat:%.3f lon:%.3f]%n", lat, lng);
            var firstPoint = coords.get(0);
            processPoint(firstPoint[0], firstPoint[1], p1);
            System.out.println("------------------------");
            coords.forEach(s->processPoint(s[0], s[1], p1)); //passing a lambda exp in the lambda exp using the local variable
            System.out.println("------------------------");
            coords.forEach(s->processPoint(s[0], s[1],
                    (lat, lng) -> System.out.printf("[lat:%.3f lon:%.3f]%n", lat, lng))); //lambda concatenation

        }

        public static <T> void processPoint(T t1, T t2, BiConsumer<T,T> consumer) {
            consumer.accept(t1, t2);
        }
}
