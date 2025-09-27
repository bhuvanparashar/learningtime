package com.bparashar.learningtime.dsa.basic;

public class BinarySearch {
    public static int binarySearch(int numbers[], int key) {
        int start = numbers[0];
        int end = numbers.length-1;


        while (start <= end) {
            int mid = (start + end) / 2;
            //comparisons
            if(numbers[mid] == key) {
                return mid;
            }
            if(numbers[mid] < key) { //right half
                start = mid+1;
            }
            else{ //left half
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16, 18};
        int key = 10;
        System.out.println("Index for Key is : " +binarySearch(numbers, key));
    }
}
