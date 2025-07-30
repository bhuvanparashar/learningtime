import java.util.stream.Collectors;

public class Main {
        public static void main(String[] args) {
            String input = "Bhuvan";
            System.out.println(input);
            System.out.println("-----");
            System.out.println("Using String : " +usingString(input));
            System.out.println("using String without converting into CharArray : " +usingStringWithoutCharArray(input));
            System.out.println("Using StringBuilder : " +usingStringBuilder(input));
            System.out.println("Using Streams : " +usingStreams(input));
            System.out.println("Using Recursion : " +usingRecursion(input));
        }
        public static String usingString(String input) {
            String reversedString = "";
            for (int i = input.toCharArray().length-1; i >= 0; i--) {
                reversedString = reversedString.concat(String.valueOf(input.toCharArray()[i]));
            }
            return reversedString;
        }

        public static String usingStringWithoutCharArray(String input) {
            String reversedString = "";

            // Reversing the string using a for loop
            for (int i = input.length() - 1; i >= 0; i--) {
                reversedString += input.charAt(i);  // Concatenate each character in reverse order
            }

          return reversedString;
        }
        public static StringBuilder usingStringBuilder(String input) {
            StringBuilder reversedString = new StringBuilder(input); //for threadSafety use StringBuffer
            reversedString.reverse();
            return reversedString;
        }

        public static String usingStreams(String input) {
            String reversedString = input.chars() //create IntStream from the characters of the String
                    .mapToObj(c -> (char) c) // Convert int (ASCII values) to Character objects
                    .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                        //Reverse the list
                        java.util.Collections.reverse(list);
                        return list.stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining());
                    }));
            return reversedString;
        }
        public static String usingRecursion(String input) {
            if(input.isEmpty()) {
                return input;
            }
            return usingRecursion(input.substring(1)) + input.charAt(0);
        }
}