package com.bparashar.learningtime.dsa.medium.twoSumProblem.returnAllPairs;

import java.util.Arrays;

public class TwoPointersApproach {
    public static int[] findPairsTwoPointers(int[] nums, int target) {
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length-1;

        while(left<right) {
            int sum = nums[left] + nums[right];
            if(sum == target) {
                return new int[] {nums[left], nums[right]};
            }
            else if (sum<target) { //cus of the sorting
                left++;
            }
            else {
                right--; //cus of the sorting
            }
        }
        return null;
    }
    public static void main(String[] args) {
        int[] nums = {1,3,5,6,9};
        int target = 10;
        int result[] = (findPairsTwoPointers(nums, target));
        System.out.println(Arrays.toString(result));
    }
}
