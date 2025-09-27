package dsa.medium.twoSumProblem.returnAllPairs;

import java.util.HashSet;
import java.util.Set;

public class PairSum {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 7, 8, 9};
        int target = 10;

        System.out.println("Brute Force (Two Loops):");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                }
            }
        }

        System.out.println("\nOptimized (One Loop with HashSet):");
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.println(num + " + " + complement + " = " + target);
            }
            seen.add(num);
        }
    }
}
