package com.bparashar.learningtime.dsa.medium.twoSumProblem.returnAllPairs;

import java.util.*;
import java.util.stream.Collectors;

//AllPairsTwoSum
public class HSApproach {
    public static List<int[]> findAllPairs(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();
        Set<String> used = new HashSet<>();
        List<int[]> result = new ArrayList<>();

        for(int num : nums) {
            int complement = target - num;
            if(seen.contains(complement)) {
                // Avoid duplicates (e.g., 1-9 and 9-1)
                String pairKey = Math.min(num, complement) + ":" + Math.max(num, complement);
                System.out.println("pairKey : " +pairKey);
                if(!used.contains(pairKey)) {
                    result.add(new int[] {complement, num});
                    System.out.println(result.stream().map(Arrays::toString).collect(Collectors.joining(", ", "[","]")));
                    used.add(pairKey);
                    System.out.println("used : " +used);
                }
            }
            seen.add(num);
            System.out.println("seen : " +seen);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1,3,5,6,5,9};
        int target = 10;
        List<int[]> result = (findAllPairs(nums, target));
        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair));
        }
    }
}
