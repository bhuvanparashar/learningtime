package com.bparashar.learningtime.dsa.medium;

,//Objective:The objective of this exercise is to store some numbers entered by the user,
// and then sort them in descending order.

//Question:Sorted Array
//Create a program using arrays that sorts a list of integers in descending order.
//
//Descending order is highest value to lowest.
//
//In other words if the array had the values in it
//
//Explain
//[106, 26, 81, 5, 15] your program should ultimately have an array with
//
//Explain
//[106, 81, 26, 15, 5] in it.
//
//Set up the program so that the numbers to sort are read in from the keyboard (Scanner).
//
//
//
//Implement the following methods:
//
//getIntegers has one parameter of type int which is the size of the array. It returns an array of entered integers from the keyboard.
//
//printArray accepts an array and prints out the contents of the array. It should be printed in the following format:
//
//Element 0 contents 106
//Element 1 contents 81
//Element 2 contents 26
//Element 3 contents 15
//Element 4 contents 5
//sortIntegers accepts the unsorted array. It should sort the array and return a new array containing the sorted numbers.

import java.util.Scanner;
import java.util.Arrays;

public class ChallenegeWithProblemStatement {

        public static int[] getIntegers(int capacity) {

            Scanner scanner = new Scanner(System.in);
            int[] array = new int[capacity];
            System.out.println("Enter " + capacity + " integer values:\r");
            for (int i=0; i<array.length; i++) {
                array[i] = scanner.nextInt();
            }
            return array;
        }

        public static void printArray(int[] array) {

            for (int i=0; i<array.length; i++) {
                System.out.println("Element " + i + " contents " + array[i]);
            }
        }

        public static int[] sortIntegers(int[] array) {

            int[] sortedArray = Arrays.copyOf(array, array.length);
            boolean flag = true;
            int temp;
            while (flag) {
                flag = false;
                for (int i=0; i<sortedArray.length-1; i++) {
                    if (sortedArray[i] < sortedArray[i+1]) {
                        temp = sortedArray[i];                     // 1
                        sortedArray[i] = sortedArray[i+1];         // 2
                        sortedArray[i+1] = temp;                   // 3
                        flag = true;                               // 4
                    }
                }
            }
            return sortedArray;
        }
    }


