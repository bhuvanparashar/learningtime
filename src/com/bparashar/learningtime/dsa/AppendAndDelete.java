package com.bparashar.learningtime.dsa;

,
public class AppendAndDelete {
    public static String appendAndDelete(String s, String t, int k) {

        int commonLength = 0;

        while (commonLength < s.length() && commonLength < t.length()) {
            if (s.charAt(commonLength) == t.charAt(commonLength)) {
                commonLength++;
            } else {
                break;
            }
        }

        int deletes = s.length() - commonLength;
        int appends = t.length() - commonLength;
        int minOps = deletes + appends;

        if (k == minOps) {
            return "Yes";
        } else if (k > minOps) {
            // If leftover operations are enough to delete entire s and build t plus leftover extra operations (even or odd)
            if (k >= s.length() + t.length()) {
                return "Yes";
            }
            // Otherwise, leftover should be even for you to do balanced extra deletes and appends
            else if ((k - minOps) % 2 == 0) {
                return "Yes";
            } else {
                return "No";
            }
        } else {
            return "No";
        }

    }
    public static void main(String[] args) {
        // Test cases
        System.out.println(appendAndDelete("hackerhappy", "hackerrank", 9)); // Yes
        System.out.println(appendAndDelete("aba", "aba", 7));                // Yes
        System.out.println(appendAndDelete("abc", "def", 6));                // Yes
        System.out.println(appendAndDelete("abcd", "abcdert", 10));         // No
    }

    public static String actualSimulationOfAppendAndDelete(String s, String t, int k) {
        StringBuilder current = new StringBuilder(s);
        int operations = 0;

        //Step 1: Remove chars until s is a prefix of t
        while(!t.startsWith(current.toString())) {
            current.deleteCharAt(current.length()-1);
            operations++;
            if(current.length() == 0) {
                break;
            }
        }

        //Step 2: Add the remaining part of it.
        String remaining = t.substring(current.length());
        operations += remaining.length();

        // Step 3: Can we make up the rest with "no-op" deletes on empty?
        if (operations > k) {
            return "No";
        }

        int leftover = k - operations;

        // You can always waste even-numbered leftovers (delete & append same letter)
        // or delete from empty string if you've cleared everything
        if (leftover % 2 == 0 || k >= s.length() + t.length()) {
            return "Yes";
        } else {
            return "No";
        }
    }
}