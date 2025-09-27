package com.bparashar.learningtime.dsa.basic;

public class SquareInteger {
    public static int squares(int a, int b) {
        if (b < 0) {
            // Range is completely negative, no squares possible
            return 0;
        }

        // Adjust lower bound if negative
        if (a < 0) {
            a = 0;
        }

        int start = (int) Math.ceil(Math.sqrt(a));
        int end = (int) Math.floor(Math.sqrt(b));
        int count = end - start + 1;

        return count > 0 ? count : 0;
    }

    public static void main(String[] args) {
        System.out.println(squares(17, 24));
    }
}
