package com.bparashar.learningtime.advanced.lambdastime.challenges;

import java.util.function.Supplier;

public class LambdaExpWithSupperInfAndAssignmentToVariable {
    public static void main(String[] args) {
        Supplier<String> iLoveJava = () -> "I Love Java";
        Supplier<String> iLoveJava2 = () -> {
            return "I Love Java but with Code Block in the Lambda Expression.";
        };
        System.out.println(iLoveJava.get());
        System.out.println(iLoveJava2.get());
        
    }
}
