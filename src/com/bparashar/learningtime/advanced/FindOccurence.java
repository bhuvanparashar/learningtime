package com.bparashar.learningtime.advanced;

,public class FindOccurence {
    public static void main(String[] args) {
        int[] arr = {6, 7, 4, 5, 9, 3, 5, 4};
        int[] arr2 = {5,5,5,5};
        int[] arr3 = {6, 7, 4, 9, 9, 3, 9, 2};
//        System.out.println(firstOccurence(arr3, 5, 0));
//        System.out.println(lastOccurence(arr3, 5, 0));
        System.out.println(lastOccurenceUsingLoop(arr3, 5));
    }

    public static int firstOccurence(int[] arr, int key, int i){
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOccurence(arr, key, i+1);
    }
    public static int firstOccurenceUsingLoop(int[] arr, int key){
        for(int i = 0; i < arr.length; i++) {
            System.out.println("Check for i : " +i);
            if(arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static int lastOccurence(int[] arr, int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        int isFound = lastOccurence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key) {
            return i;
        }
        return isFound;
    }

    public static int lastOccurenceUsingLoop(int[] arr, int key) {
        for(int i = arr.length-1; i >= 0; i--) {
            System.out.println("Check for i using iterations from the end : " + i + " with element value : " +arr[i]);
            if(arr[i] == key) {
               return i;
            }
        }

        for(int i = 0; i<=arr.length-1; i++) {
            int lastIndex = -1;
            System.out.println("Check for i using iterations from the beginning  : " + i + " with element value : " +arr[i]);
            if(arr[i] == key) {
               lastIndex = i;
            }
        }
        return -1;
    }

}
