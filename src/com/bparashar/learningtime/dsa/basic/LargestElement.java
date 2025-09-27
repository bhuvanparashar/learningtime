package com.bparashar.learningtime.dsa.basic;

public class LargestElement {
    public static int getLargest(int numbers[]) {
        int largest = Integer.MIN_VALUE; //-infinity
        for(int i = 0; i<numbers.length; i++) {
            if(numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }
    public static int getSmallest(int numbers[]) {
        int smallest = Integer.MAX_VALUE; //infinity
        for(int i = 0; i<numbers.length; i++) {
            if(numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        return smallest;
    }
    public static void main(String[] args) {
        int numbers[] = {-1, 2, -800000000, 4, 5};
        System.out.println("Largest Value is : " +getLargest(numbers));
        System.out.println("Smallest Value is : " +getSmallest(numbers));
    }
}
