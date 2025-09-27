package com.bparashar.learningtime.advanced.streamstime.streamsTest;

import java.util.*;

public class AggregationProblem1 {
    public static void main(String[] args) {
       String[] arrayString = new String[21];

        arrayString[0] = "TransactionID,Date,Customer,Product,Category,Quantity,UnitPrice,TotalAmount,PaymentMethod,Region";
        arrayString[1] = "1001,2024-01-01,Alice,Apple,Food,5,1.50,7.50,Credit Card,North";
        arrayString[2] = "1002,2024-01-02,Bob,Banana,Food,3,0.75,2.25,Debit Card,South";
        arrayString[3] = "1003,2024-01-02,Alice,TV,Electronics,1,400,400,Credit Card,North";
        arrayString[4] = "1004,2024-01-03,Charlie,Laptop,Electronics,2,800,1600,PayPal,West";
        arrayString[5] = "1005,2024-01-03,Bob,Apple,Food,2,1.50,3.00,Cash,South";
        arrayString[6] = "1006,2024-01-04,Dave,TV,Electronics,1,350,350,Credit Card,East";
        arrayString[7] = "1007,2024-01-04,Eve,Banana,Food,10,0.75,7.50,Debit Card,North";
        arrayString[8] = "1008,2024-01-05,Frank,Laptop,Electronics,1,750,750,PayPal,West";
        arrayString[9] = "1009,2024-01-06,Alice,Banana,Food,6,0.75,4.50,Credit Card,North";
        arrayString[10] = "1010,2024-01-06,Bob,TV,Electronics,1,400,400,Debit Card,South";
        arrayString[11] = "1011,2024-01-07,Charlie,Headphones,Electronics,4,50,200,PayPal,West";
        arrayString[12] = "1012,2024-01-08,Dave,Orange,Food,8,1.25,10.00,Credit Card,East";
        arrayString[13] = "1013,2024-01-08,Eve,Laptop,Electronics,1,850,850,Debit Card,North";
        arrayString[14] = "1014,2024-01-09,Frank,Apple,Food,3,1.50,4.50,Cash,West";
        arrayString[15] = "1015,2024-01-09,Alice,Phone,Electronics,1,600,600,Credit Card,North";
        arrayString[16] = "1016,2024-01-10,Bob,TV,Electronics,2,375,750,Debit Card,South";
        arrayString[17] = "1017,2024-01-10,Charlie,Orange,Food,5,1.25,6.25,PayPal,West";
        arrayString[18] = "1018,2024-01-11,Dave,Headphones,Electronics,2,55,110,Credit Card,East";
        arrayString[19] = "1019,2024-01-11,Eve,TV,Electronics,1,390,390,Debit Card,North";
        arrayString[20] = "1020,2024-01-12,Frank,Orange,Food,12,1.25,15.00,Cash,West";

        // Use a Map to store the sum of totals by region
        Map<String, Double> regionTotalAmount = new HashMap<>();

        // Processing data and accumulating the sum
        for (int i = 1; i <= arrayString.length - 1; i++) {
            String[] fromValueArray = arrayString[i].split(",");
            for(int j = 0; j < fromValueArray.length-1; j++){
                System.out.println(j + ":" + fromValueArray[j] + " ");
            }
            String totalAmount = fromValueArray[7];  // The TotalAmount column
            String region = fromValueArray[9];      // The Region column

            // Convert the total amount to double and add it to the region's total
            double amount = Double.parseDouble(totalAmount);

            // If the region already exists in the map, add the amount to the existing value
            if (regionTotalAmount.containsKey(region)) {
                regionTotalAmount.put(region, regionTotalAmount.get(region) + amount);
            } else {
                // Otherwise, add the region with the initial amount
                regionTotalAmount.put(region, amount);
            }
        }
        // Output the region totals
        for (Map.Entry<String, Double> entry : regionTotalAmount.entrySet()) {
            System.out.println("Region: " + entry.getKey() + ", Total Amount: " + entry.getValue());
        }
    }

    public static class ArraySum {
        public static void main(String[] args) {
            int[] arr = {3, 6, 5, 3, 6, 4, 7, 9};
            int target = 9;
            List<int[]> pairs = findSumOfArrayUsingHashSet(arr, target);

                if (pairs != null) {
                for (int[] pair : pairs) {
                    System.out.println(pair[0] + " + " + pair[1] + " = " + target);
                }
            } else {
                System.out.println("No pair found.");
            }
        }

        //by me
        public static List<int[]> findSumOfArrayUsingHashSet(int[] input, int targetSum) {
            HashSet<Integer> seen = new HashSet<>();
            List<int[]> result = new ArrayList<>();

            for(Integer n : input) {
                int complement = targetSum - n;
                if(seen.contains(complement)) {
                    result.add(new int[]{complement, n});
                }
                seen.add(n);
                System.out.println(seen);
            }
            return result.isEmpty() ? null : result; // Return the list of pairs, or null if no pairs were found
        }

        public static int[] findSum(int[] arr, int targetSum){
            HashSet<Integer> set = new HashSet<>(); //created a new Hashet.
            for (Integer num : arr) { //traversing the hashset
                int complement = targetSum - num; //initliazaing the complement
                if(set.contains(complement)) { //if there then returning the array
                    return new int[]{complement, num};
                }
                set.add(num); //adding the num variable.
                System.out.println(set);
            }
           return null;
        }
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


    }
}
