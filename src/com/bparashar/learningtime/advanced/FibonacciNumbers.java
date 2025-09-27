package com.bparashar.learningtime.advanced;

,public class FibonacciNumbers {
    public static void main(String[] args) {
        int n = 25;
        System.out.println(fibonacciSeries(23));
        System.out.println(fibonacciSeries(24));
        System.out.println(fibonacciSeries(25));
        System.out.println(fibonacciSeries(26));
        System.out.println(fibonacciSeries(27));
        System.out.println(fibonacciSeries(28));
    }
    public static int fibonacciSeries(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        int fibN = fibonacciSeries(n-1) + fibonacciSeries(n-2);
       return fibN;
    }

}
