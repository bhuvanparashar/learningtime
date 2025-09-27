package com.bparashar.learningtime.algorithms.basics;

public class BubbleSort {
    public static void main(String[] args) {
        int[] nums = {5, 2, 1, 3 ,4};
        int[] nums1 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] nums2 = {1,2,3,4,5};
        bubbleSortAlgo(nums1);
        com.bparashar.learningtime.fundamentals.PrintArray.printArray(nums1);
    }
    public static void bubbleSortAlgo(int[] array) { //TC - O(np2) --> cus two loops run.
        int swaps = 0;
        for(int turn = 0; turn<array.length-1; turn++) {
            for(int j = 0; j<array.length-1-turn; j++) {
                if (array[j] > array[j+1]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Number of swaps : " +swaps);
    }

}
