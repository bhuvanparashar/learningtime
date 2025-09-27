package com.bparashar.learningtime.dsa.basic;

public class StringComparison {
    public static void main(String[] args) {
        String str = "Bhanu";
        String str1 = "Bhanu";
        String str2 = new String("Bhanu");
        if(str==str1) {
            System.out.println("Strings are equal");
        }
        else {
            System.out.println("Strings are not equal");
        }
        if (str1==str2) {
            System.out.println("Strings are equal");
        }
        else {
            System.out.println("Strings are not equal.");
        }
        if (str1.equals(str2)) {
            System.out.println("Yes, strings are equal.");
        }
        else {
            System.out.println("No, strings are not equal.");
        }
    }
}
