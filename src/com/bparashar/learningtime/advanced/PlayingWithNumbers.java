package com.bparashar.learningtime.advanced;

,public class PlayingWithNumbers {
    public static void main(String[] args) {
        int n = 6;
        System.out.println(sumofNaturalNumbers(n));
    }
    public static void printDecreasing(int n){
        if(n==1) {
            System.out.println(n);
            return;
        }
        System.out.println(n + " ");
        printDecreasing(n-1);
    }
    public static void printIncreasing(int n){
        if(n == 1) {
            System.out.println(n);
            return;
        }
        printIncreasing(n-1);
        System.out.println(n);
    }
    public static int printFactorial(int n) {
        if(n == 0) {
            return 1;
        }
        int fnm1 = printFactorial(n-1);
        int fn = n * printFactorial(n-1);
        return fn;
    }
    public static int sumofNaturalNumbers(int n) {
        int sum = 0;
        if(n == 1) {
            return 1;
        }
        sum = n + sumofNaturalNumbers(n-1);
        return sum;
    }
}