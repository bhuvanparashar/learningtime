package com.bparashar.learningtime.dsa.medium.twoSumProblem.returnAllPairs;

import java.util.HashMap;
import java.util.HashSet;

public class HashMapAndHashSet {

    public static int[] findPairWithSumUsingHashSet(int[] nums, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for(int num : nums){
            int complement = target - num;
            if(seen.contains(complement)) {
                return new int[] {complement, num};
            }
            seen.add(num);
            System.out.println(seen);
        }
        return null;

/*        Iteration	num	complement = target - num	seen.contains(complement)	Action
        1	1	9	❌ No	Add 1 to seen → {1}
        2	3	7	❌ No	Add 3 → {1, 3}
        3	5	5	❌ No	Add 5 → {1, 3, 5}
        4	6	4	❌ No	Add 6 → {1, 3, 5, 6}
        5	9	1	✅ Yes	Return [1, 9]

*/
    }

    public static int[] findPairWithSumUsingHashMap(int[] arr, int target) {
            // Initialize a HashMap to track the frequency of elements we've seen
            HashMap<Integer, Integer> seen = new HashMap<>();

            // Traverse through the array
            for (int num : arr) {
                int complement = target - num;

                // Check if the complement exists in the HashMap
                if (seen.containsKey(complement)) {
                    // Return the pair if we found a match
                    return new int[] {complement, num};
                }
                // Add the current number to the HashMap
                seen.put(num, seen.getOrDefault(num, 0) + 1);
                System.out.println(seen);
            }
            // If no pair is found, return null
            return null;

       /* Iteration	num	complement = target - num	seen.containsKey(complement)	Action
        1	1	9	❌ No	Add 1:1 → {1=1}
        2	3	7	❌ No	Add 3:1 → {1=1, 3=1}
        3	5	5	❌ No	Add 5:1 → {1=1, 3=1, 5=1}
        4	6	4	❌ No	Add 6:1 → {1=1, 3=1, 5=1, 6=1}
        5	9	1	✅ Yes	Return [1, 9]
        */

        }
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6, 5, 9};
        int target = 10;

        int[] result = findPairWithSumUsingHashMap(arr, target);

        if (result != null) {
            System.out.println("Pair found: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No pair found.");
        }
    }
}
