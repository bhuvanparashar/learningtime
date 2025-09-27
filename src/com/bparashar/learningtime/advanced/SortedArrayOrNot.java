package com.bparashar.learningtime.advanced;

,public class SortedArrayOrNot {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 7};
        System.out.println(isSortedUsingLoop(arr));
    }
    public static boolean isSorted(int[] arr, int i) {
        if(i == arr.length-1) {
            return true;
        }
        if (arr[i] > arr[i+1]) {
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static boolean isSortedUsingLoop(int[] arr) {
        for(int i = 0; i<arr.length-1; i++) {
            System.out.println(arr[i] + " with " + arr[i+1]);
            if(arr[i] > arr[i+1]) {
                return false;
            }
        } return true;
    }
}
