package com.bparashar.learningtime.dsa.basic;

public class PairsInArray {
    public static void makePairs(int numbers[]) {
        int totalPairs = 0;
        int n = numbers.length;
//        int totalPairs = n * (n - 1) / 2;  // Use the formula to calculate total pairs
        for(int i = 0; i < numbers.length; i++) {
            int current = numbers[i];
            for(int j = i+1; j<numbers.length; j++) {
                System.out.println("(" + current + " , " + numbers[j] + ")");
                totalPairs++;
            }
            System.out.println();
        }
        System.out.println("Total Pairs in the array is : " +totalPairs);
    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10};
       makePairs(numbers);
    }
}
