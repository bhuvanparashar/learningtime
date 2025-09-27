package com.bparashar.learningtime.dsa.medium.twoSumProblem.returnAllPairs;

import java.util.Arrays;

public class BruteForceApproach {
    public static int[] findPairsWithBruteForce(int nums[], int target) {
        for(int i = 0; i<nums.length; i++) {
            for(int j = i+1; j<nums.length; j++) {
                if(nums[i] + nums[j] == target) {
                    return new int[] {nums[i], nums[j]};
                }
            }
        }
        return null;
    }
    public static void main(String[] args) {
        int[] nums = {1,3,5,6,9};
        int target = 10;
        int result[] = (findPairsWithBruteForce(nums, target));
        System.out.println(Arrays.toString(result));
    }
}
