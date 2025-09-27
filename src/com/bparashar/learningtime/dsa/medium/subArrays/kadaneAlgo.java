package com.bparashar.learningtime.dsa.medium.subArrays;

public class kadaneAlgo {
    public static void kadanes(int numbers[]) {
        // Edge case: empty array
        if (numbers == null || numbers.length == 0) { 
            System.out.println("The input array is empty or has null values.");
        }

        int maxSum = Integer.MIN_VALUE;
        int currentsum = 0;

        boolean allNegative = true;

        for(int i = 0; i<numbers.length; i++) {

            // Check if the current number is positive, then we know not all are negative
            if (numbers[i] > 0) {
                allNegative = false;
            }
            currentsum = currentsum + numbers[i];
            if(currentsum < 0){
                currentsum = 0;
            }
            maxSum = Math.max(currentsum, maxSum);
        }
        if (allNegative) {
            maxSum = Integer.MIN_VALUE; // Resetting the maxSum value from zero to Min_Value will handle the Edge case of all -ve elements in the array.
            for (int num : numbers) {
                maxSum = Math.max(maxSum, num);
            }
        }
        System.out.println("The maximum sum is : " +maxSum);
    }
    public static void main(String[] args) {
        int numbers[] = {-20, -33, -83, -13};
        kadanes(numbers);
    }
}
