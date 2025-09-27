package com.bparashar.learningtime.dsa.basic;

,import java.util.Arrays;
import java.util.Random;

public class SortArray {
    public static void main(String[] args) {

        int[] unsortedArray = getRandomArray(5);
        System.out.println(Arrays.toString(unsortedArray));
        int[] sortedArray = sortIntegers(new int[] {2,8,35});
        }
        private static int[] sortIntegers(int[] array){
            System.out.println(Arrays.toString(array));
            //printing a sorted array into descending order
            int[] sortedArray = Arrays.copyOf(array, array.length);
            boolean flag = true;
            int temp;
            while (flag) {
                flag = false;
                for (int i = 0; i < sortedArray.length - 1; i++) { //we are doing this with swapping strategy.
                    if (sortedArray[i] < sortedArray[i + 1]) {
                        temp = sortedArray[i]; //initializing the temp variable with current index value
                        sortedArray[i] = sortedArray[i + 1]; //intializing the current index value with next value
                        sortedArray[i + 1] = temp; //initializing the next index value with temp (last current index value)
                        //because we are comparing two elements in each iteration, we'll stop comparing at the element, that
                        // is just previous to the last element.
                        flag = true; //putting flag as true.
                        System.out.println("--------------->In for loop"+Arrays.toString(sortedArray));
                    }
                }
                System.out.println("--------------->IN while loop" +Arrays.toString(sortedArray));
            }
    return sortedArray;
    }

    private static int[] getRandomArray(int length) {
        Random random = new Random();
        int[] newInt = new int[length]; //creating a new array and setting it to the size, that was passed in as the method's argument

        //next I want to assign a random number, to each element in the array
        for(int i = 0; i<length; i++) {
            newInt[i] = random.nextInt(100); //if we don't pass the exclusive upper bound then any number from zero to the maximum
            // value of the integer in Java can be assigned to the element.
        }
        return newInt;
    }

}
