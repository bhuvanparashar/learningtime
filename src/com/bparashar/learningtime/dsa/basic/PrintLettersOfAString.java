package com.bparashar.learningtime.dsa.basic;

public class PrintLettersOfAString {
    public static void main(String[] args) {
        String fullName = "Bhuvan Parashar";
        printLetters(fullName);
    }
    public static void printLetters(String str) {
        for (int i=0; i<str.length(); i++) {
            System.out.println(str.charAt(i) + " ");
        }
       // System.out.println("ding");
    }
}
