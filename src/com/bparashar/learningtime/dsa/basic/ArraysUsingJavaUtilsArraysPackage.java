package com.bparashar.learningtime.dsa.basic;

,import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class ArraysUsingJavaUtilsArraysPackage {
    public static void main(String[] args) {
        int[] firstArr = getRandomArray(10);
        System.out.println(Arrays.toString(firstArr));
        Arrays.sort(firstArr);

        System.out.println(Arrays.toString(firstArr));

        //to get the same value for all the elements in the array but not do this using array initializer method, we go for fill method.
        int[] secondArr = new int[10];
        System.out.println(Arrays.toString(secondArr));
        Arrays.fill(secondArr, 5);
        System.out.println(Arrays.toString(secondArr));

        //we can also make the copy of an array and make changes in the copy.
        int[] thirdArr = getRandomArray(10);
        System.out.println(Arrays.toString(thirdArr));

        int[] fourthArr = Arrays.copyOf(thirdArr, thirdArr.length);
        System.out.println(Arrays.toString(fourthArr));
        Arrays.sort(fourthArr);
        System.out.println(Arrays.toString(thirdArr));
        System.out.println(Arrays.toString(fourthArr));
        //but here is one catch with this array, for primitives the values get copied,
        //but for objects, object references get copied.

        int[] smallerArray = Arrays.copyOf(thirdArr, 5);
        System.out.println(Arrays.toString(smallerArray));
        int[] largerArray = Arrays.copyOf(thirdArr, 15);
        System.out.println(Arrays.toString(largerArray));


        String[] sArray = {"Bhanu", "Bhuvan", "Vimal", "Vishal"};
        Arrays.sort(sArray);
        System.out.println(Arrays.toString(sArray));
        if (Arrays.binarySearch(sArray, "Bhuvan") >= 0) {
            System.out.println("match found.");
        }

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
