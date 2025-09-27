package com.bparashar.learningtime.dsa.basic;

,public class FibonacciSeries {
    public static void main(String[] args) {
        int num1=0, num2=1, fib;
        System.out.print(num1 + " " + num2);
        int count = 5;
        for(int i=0; i<count; i++) {
            fib = num1+num2;
            System.out.print(" " + fib);
            num1=num2;
            num2=fib;
        }
    }
}
