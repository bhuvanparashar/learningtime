package com.bparashar.learningtime.dsa.medium.subArrays;

public class SubArrays {
    public static void printSubarrays(int numbers[]) {
        int totalSubArrays = 0;
        for(int i = 0; i<numbers.length; i++) {
            int start = i;
            for(int j = i+1; j<numbers.length; j++) {
                int end = j;
                for(int k = start; k<end; k++) {
                    System.out.println(numbers[k] + " ");
                }
                totalSubArrays++;
            }
            System.out.println("------");
        }
//        System.out.println(totalSubArrays);
    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};
        printSubarrays(numbers);
    }
}
