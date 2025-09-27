package com.bparashar.learningtime.dsa.buildingBlocks;

import java.util.Scanner;

public class ArraysDeclaration {
    public static void main(String[] args) {

        int marks[] = new int[100];
//        int numbers[] = {1, 2, 3};
        String fruits[] = {"apple", "mango", "guava"};
//
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("phy : " +marks[0]);
        System.out.println("chem : " +marks[1]);
        System.out.println("maths : " +marks[2]);

        marks[2] = 100;
        System.out.println("maths : " +marks[2]);

        int percentage = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println("Percentage : "  +percentage);
    }
}
