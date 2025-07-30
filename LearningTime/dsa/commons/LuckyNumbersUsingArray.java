package Test.LuckyNumbers;

import java.util.Scanner;

public class LuckyNumbersUsingArray {

        public static int countNearlyLuckyNumbers(int[] numbers) {
            // Lucky digits to check for (3, 4, 7)
            int[] luckyDigits = {3, 4, 7};
            int nearlyLuckyCount = 0;

            // Loop through each number in the array
            for (int number : numbers) {
                int luckyCount = 0;
                // Process each digit of the number
                while (number > 0) {
                    int digit = number % 10;  // Get the last digit
                    for (int luckyDigit : luckyDigits) {
                        if (digit == luckyDigit) {
                            luckyCount++;
                        }
                    }
                    number = number / 10;  // Remove the last digit
                }

                // If the lucky count is 3, 4, or 7, it’s considered nearly lucky
                if (luckyCount == 3 || luckyCount == 4 || luckyCount == 7) {
                    nearlyLuckyCount++;
                }
            }

            return nearlyLuckyCount;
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

