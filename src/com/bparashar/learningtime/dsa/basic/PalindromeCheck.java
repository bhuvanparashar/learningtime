package com.bparashar.learningtime.dsa.basic;

public class PalindromeCheck {
    public static void main(String[] args) {
        String str = "racecar";
        String str1 = "noon";
        String str2 = "Bhuvan";
        System.out.println(isPalindrome(str));
        System.out.println(isPalindrome(str1));
        System.out.println(isPalindrome(str2));
    }
    public static boolean isPalindrome(String str) {
        for (int i =0; i<str.length()/2; i++) {
            int n=str.length();
            if(str.charAt(i)!=str.charAt(n-i-1)){
                //not palindrome
                return false;
            }
        } return true;
    }
}
