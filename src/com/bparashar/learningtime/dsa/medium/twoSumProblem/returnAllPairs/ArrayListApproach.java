package com.bparashar.learningtime.dsa.medium.twoSumProblem.returnAllPairs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListApproach {
    public static void main(String[] args) {
        int[] nums = {1,3,7,6,9};
        int target = 10;
        int result[] = (findPairsTwoPointersUsingArrayList(nums, target));
        System.out.println(Arrays.toString(result));
    }

        private static int[] findPairsTwoPointersUsingArrayList(int[] nums, int target) {
            List<Integer> seen = new ArrayList<>();
            for(int num : nums) {
                int complement = target - num;
                if(seen.contains(complement)) {
                    return new int[]{complement,num};
                }
                seen.add(num);
                System.out.println(seen);
            }
            return null;
        }
    }
