package com.bparashar.learningtime.algorithms.basics;

public class SelectionSort {
    public static void main(String[] args) {
        int[] nums = {5, 2, 1, 3 ,4};
        int[] nums1 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] nums2 = {1,2,3,4,5};
        selectionSortAlgo(nums1);
        Main.printArray(nums1);
    }
    public static void selectionSortAlgo(int[] array) {
        for(int i = 0; i<array.length-1; i++) {
            int minimumPosition = i;
            for(int j = i+1; j < array.length; j++) {
                if(array[minimumPosition] > array[j]) {
                    minimumPosition = j;
                }
            }
            //swap
            int temp = array[minimumPosition];
            array[minimumPosition] = array[i];
            array[i] = temp;
        }
    }
}
