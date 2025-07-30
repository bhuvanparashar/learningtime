package Test.LuckyNumbers;

import java.util.Scanner;

public class LuckyNumbersUsingArrayToArrayConversion {

        public static int countNearlyLuckyNumbers(int[] numbers) {
            // Lucky digits to check for (3, 4, 7)
            int[] luckyDigits = {3, 4, 7};
            int nearlyLuckyCount = 0;

            // Loop through each number in the array
            for (int number : numbers) {
                // Convert the number to an array of digits
                int[] digits = convertToDigits(number);
                int luckyCount = 0;

                // Count how many lucky digits (3, 4, 7) are in the number
                for (int digit : digits) {
                    for (int luckyDigit : luckyDigits) {
                        if (digit == luckyDigit) {
                            luckyCount++;
                        }
                    }
                }

                // If the lucky count is 3, 4, or 7, it’s considered nearly lucky
                if (luckyCount == 3 || luckyCount == 4 || luckyCount == 7) {
                    nearlyLuckyCount++;
                }
            }

            return nearlyLuckyCount;
        }

        // Method to convert an integer into an array of digits
        public static int[] convertToDigits(int number) {
            String numStr = Integer.toString(number);  // Convert integer to string
            int[] digits = new int[numStr.length()];   // Create an array of the same length as the string

            // Loop to convert each character in the string to an integer
            for (int i = 0; i < numStr.length(); i++) {
                digits[i] = numStr.charAt(i) - '0';  // Convert each character to its integer value
            }

            return digits;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Take the number of elements in the array
            System.out.print("Enter the number of elements in the array: ");
            int n = scanner.nextInt();

            // Take the elements of the array (int type)
            int[] numbers = new int[n];
            System.out.print("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                numbers[i] = scanner.nextInt();
            }

            // Call the method to count nearly lucky numbers
            int result = countNearlyLuckyNumbers(numbers);

            // Output the result
            System.out.println("Output = " + result);
        }
    }
