package com.bparashar.learningtime.dsa.medium.subArrays;

public class SumOfSubArrays {
    public static void sumSubarrays(int numbers[]) {
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int currentsum = 0;
        for(int i = 0; i<numbers.length; i++) {
            int start = i;
            for(int j = i+1; j<numbers.length; j++) {
                int end = j;
                int currentSum = 0;
                for(int k = start; k<=end; k++) {
                    System.out.println(numbers[k] + " ");
                    currentSum += numbers[k];
                }
                System.out.println("Sum of current Array Elements : " +currentSum);
                if(currentSum>maxSum) {
                    maxSum = currentSum;

                }
                if(currentSum<minSum) {
                    minSum = currentSum;
                }
            }
            System.out.println();
        }
        System.out.println("The maximum sum is : " +maxSum);
        System.out.println("The Minimum sum is : " +minSum);
    }
    public static void main(String[] args) {
        int numbers[] = {1, -2, 6, -1, 3};
        sumSubarrays(numbers);
    }
}
