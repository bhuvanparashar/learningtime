package com.bparashar.learningtime.fundamentals;

,import java.util.Scanner;

public class BionomailCoefficient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        System.out.println(bioCoeff(n,r));
    }
    public static int factorial(int n) {
       int f = 1;
        for(int i=1; i<=n; i++) {
            f = f*i;
            //  System.out.println(n*i);
        }
        return f;
    }
    public static int bioCoeff(int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_diff = factorial(n-r);
        int coeff = fact_n/(fact_r*fact_diff);
        return coeff;
    }
}
