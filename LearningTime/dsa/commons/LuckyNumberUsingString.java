package Test.LuckyNumbers;

import java.util.Scanner;

public class LuckyNumberUsingString {
    public static int countNearlyLuckyNumbers(String[] numbers) {
            // Define the lucky digits
            String luckyDigits = "347";
            int nearlyLuckyCount = 0;

            // Loop through each number
            for (String number : numbers) {
                int luckyCount = 0;

                // Count how many lucky digits (3, 4, 7) are in the number
                for (char digit : number.toCharArray()) {
                    if (luckyDigits.indexOf(digit) != -1) {
                        luckyCount++;
                    }
                }

                // Check if the count of lucky numbers is 3, 4, or 7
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
            scanner.nextLine();  // Consume newline

            // Take the elements of the array
            String[] numbers = new String[n];
            System.out.print("Enter the elements of the array: ");
            for (int i = 0; i < n; i++) {
                numbers[i] = scanner.nextLine();
            }

            // Call the function to count nearly lucky numbers
            int result = countNearlyLuckyNumbers(numbers);

            // Output the result
            System.out.println("Output = " + result);
        }
}
