package com.bparashar.learningtime.dsa.basic;

import java.util.Arrays;
import java.util.Scanner;

public class DiffMethodsToReverseArrays {
    public static void main(String[] args) {
        int[] returnedArray = readIntegers();
        System.out.println("Entered Array : " +Arrays.toString(returnedArray));
   //     reverse(returnedArray);
   //     System.out.println("Final array after reverse : " +Arrays.toString(returnedArray));
        int[] reversedCopy = reverseCopy(returnedArray);
        System.out.println("Final array after reversedCopy : " +Arrays.toString(reversedCopy));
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
    private static void reverse(int[] array){
        int maxIndex = array.length-1;
        int halfLength = array.length / 2; //we are only swapping half of the array cus as we swap the half array,
        //the other half of the array is already swapped.
        for(int i =0; i < halfLength; i++) {
            int temp = array[i];
            array[i] = array[maxIndex-i];
            array[maxIndex-i] = temp;
            System.out.println("--->" + Arrays.toString(array));
        }
    }
    private static int[] reverseCopy(int[] array) {
        int[] reversedArray = new int[array.length];
        int maxIndex = array.length-1;
        for(int el : array) {
            reversedArray[maxIndex--] = el; //used post decrement operator cus the decrement happens after
            //any expression this operator maybe participating in, is evaluated.
        }
        return reversedArray;

    }
}
