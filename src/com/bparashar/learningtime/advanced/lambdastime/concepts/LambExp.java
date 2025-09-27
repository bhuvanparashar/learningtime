package com.bparashar.learningtime.advanced.lambdastime.concepts;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;

public class LambExp {
    public static void main(String[] args) {
        List<String> list =  new ArrayList<>(List.of("alpha", "bravo",
                "charlie", "delta"));
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("---------------------");
      //  list.forEach((s)-> System.out.println(s));
        list.forEach((var myString)-> System.out.println(myString));

        System.out.println("---------------------");
        list.forEach((var myString) -> {
            char first = myString.charAt(0);
            System.out.println(myString + " means " + first);
                }
        );
        int result = calculator((var a, var b) -> a + b, 5, 2);
        var result2 = calculator((a,b) -> a / b, 10.0, 2.5);
        var result3= calculator(
                (a,b) -> a.toUpperCase() + " " + b.toUpperCase(), "Bhuvan", "Parashar"
        );

        int resultBO = calculator2((var a, var b) -> a + b, 6, 3);
        var resultBO2 = calculator2((a,b) -> a / b, 20.0, 4.5);
        var resultBO3= calculator2(
                (a,b) -> a.toUpperCase() + " " + b.toUpperCase(), "Bhanu", "Chattianya"
        );


    }
    public static <T> T calculator(Operation_SelfCreatedFuncInf<T> function, T value1, T value2){
        T result = function.operate(value1, value2);
        System.out.println("Result of operation: " +result);
        return result;
    }

    public static <T> T calculator2(BinaryOperator<T> function, T value1, T value2){
        T result = function.apply(value1, value2);
        System.out.println("Result of operation: " +result);
        return result;
    }
}
