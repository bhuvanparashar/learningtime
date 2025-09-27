package com.bparashar.learningtime.fundamentals;

,public class PrimeNumberOptimized {
    public static void main(String[] args) {
        System.out.println(isPrimeOptimized(7));
        primesInRange(20);
    }
    public static boolean isPrimeOptimized(int n) {
        boolean isPrime = true;
        if(n == 2) {
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i == 0) {
                isPrime = false;
                return isPrime;
            }
        }
        return isPrime;
    }
    public static void primesInRange(int n) {
        for (int i=2; i<=n; i++) {
            if (isPrimeOptimized(i)) {
                System.out.println(i + "");
            }
        }
        System.out.println();
    }
}
