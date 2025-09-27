package com.bparashar.learningtime.dsa.medium.subArrays;

public class Prefix_SubArraySum {
    public static void maxSubarrays(int numbers[]) {
        int maxSum = Integer.MIN_VALUE;
        int currentsum = 0;
        int prefix[] = new int[numbers.length]; //the new array in which the sum of every subarray will be stored
        prefix[0] = numbers[0]; //cus up till 0th index, the sum is same as the value at 0th index.
        for(int i=1; i<prefix.length; i++) {
            prefix[i] = prefix[i-1]+numbers[i];
        }
        for(int i=0; i<prefix.length; i++) {
            System.out.println(prefix[i] + " ");
        }
        for(int i = 0; i<numbers.length; i++) {
            int start = i;
            for(int j = i+1; j<numbers.length; j++) {
                int end = j;
                int currentSum = 0;
                currentSum = start == 0 ? prefix[end] :  prefix[end] - prefix[start-1];
                if(currentSum>maxSum) {
                    maxSum = currentSum;
                }
            }
            System.out.println();
        }
        System.out.println("The maximum sum is : " +maxSum);
    }
    public static void main(String[] args) {
        int numbers[] = {1, -2, 6, -1, 3};
        int prefixSum [] = {1, -1, 5, 4, 7};
        maxSubarrays(numbers);
    }
}
