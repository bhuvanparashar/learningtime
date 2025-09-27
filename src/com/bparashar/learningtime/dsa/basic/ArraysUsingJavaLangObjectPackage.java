package com.bparashar.learningtime.dsa.basic;

,import java.util.Arrays;

public class ArraysUsingJavaLangObjectPackage {
    public static void main(String[] args) {


        //int[] myIntArray = new int[10];

        int[] newArray;
        newArray = new int[5];
        for(int i=0; i < newArray.length; i++) {
            newArray[i] = newArray.length-i;
        }
        for (int i=0; i < newArray.length; i++) {
            System.out.println(newArray[i]);
        }
        //now doing this with enhanced for loop (for-each loop)
        System.out.println("-_--------_");
        for(int element : newArray) { //now here we need to take care of index variable of array; so this loop is less error-prone.
            System.out.println(element + " ");
        }

        System.out.println("");
        System.out.println(Arrays.toString(newArray));

        Object objectVariable = newArray;
        if(objectVariable instanceof int[]) {
            System.out.println("objectVariable is really an int array");
        }

        Object[] objArr = new Object[3];
        objArr[0] = "Hello";
        objArr[1] = new StringBuilder("World");
        objArr[2] = newArray;
        System.out.println(Arrays.deepToString(objArr));
    }

}