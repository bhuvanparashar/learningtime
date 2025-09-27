package com.bparashar.learningtime.algorithms.basics;

public class InsertionSort {
    public static void main(String[] args) {
        int[] nums = {5, 2, 1, 3 ,4};
        int[] nums1 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] nums2 = {1,2,3,4,5};
        insertionSortAlgo(nums1);
        Main.printArray(nums1);
    }
    public static void insertionSortAlgo(int[] array){
        for(int i = 1; i<array.length; i++) {
            int currentElement = array[i];
            int previousElement = i-1;

            //finding out the correct poisiton to insert
            while( previousElement >=0 && array[previousElement] > currentElement) {
                array[previousElement+1] = array[previousElement];
                previousElement--;
            }
            //insertion
            array[previousElement+1] = currentElement;
        }
    }
}
