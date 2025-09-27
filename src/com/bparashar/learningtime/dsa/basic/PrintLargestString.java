package com.bparashar.learningtime.dsa.basic;

public class PrintLargestString {
    public static void main(String[] args) {
        String fruits[] = {"apple" ,"mango","banana"};

        String largest = fruits[0]; //considering the first element should be the largest.
        for(int i=0; i< fruits.length; i++) {
            if(largest.compareTo(fruits[i]) < 0) {
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }
}
