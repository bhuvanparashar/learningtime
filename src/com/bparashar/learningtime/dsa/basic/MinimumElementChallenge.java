package com.bparashar.learningtime.dsa.basic;

,import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Scanner;

public class MinimumElementChallenge {
    public static void main(String[] args) {
     int[] returnedArray = readIntegers();
        System.out.println("Entered Array : " +Arrays.toString(returnedArray)
        );
        int returnMin = findMin(returnedArray);
        System.out.println(returnMin);
        System.out.println("The length of the array is : " +returnedArray.length);
    }
    private static int[] readIntegers() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the list of Integers:");
        String input = sc.nextLine();

        String[] splits = input.split(",");
        int[] values = new int[splits.length];
        for(int i = 0; i < splits.length; i++) {
            values[i] = Integer.parseInt(splits[i].trim());
        }
        return values;
    }
    private static int findMin(int[] array) {
        int min = Integer.MAX_VALUE;
        for (int el : array) { //looping through the array of integers passed in as argument
            if (el<min){ //checking if any element in the array of integers is greater than the index value
                        //being compared to the maximum element an Integer can hold in java.
                min = el; //if the above condition is true then, we will set the value of min as the el (index
                        //value of the array passed as argument at that time).
            }
        }
        return min;
    }
}
