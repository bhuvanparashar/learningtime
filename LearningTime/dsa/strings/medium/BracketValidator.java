package exploring.stringTest;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;

public class BracketValidator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Reading input
        String st = sc.next();

        //calling ispar method of Parenthesis class
        if(new UsingHashSet().isBalanced(st) == true) {
            System.out.println("true");
        }
        else {
            System.out.println(false);
        }
        System.out.println("~");
    }

    static class UsingStack {
        static boolean isBalanced(String s) {
            String openingBracket = "([{";
            String closingBracket = ")]}";

            Stack<Character> traceBracket = new Stack<>();

            for (int i = 0; i<s.length(); i++) {

                char ch = s.charAt(i); //Getting the current character

                // If it's an opening bracket, push it onto the stack
                if (openingBracket.indexOf(ch) >=0) {
                    traceBracket.push(ch);
                }
                else if (closingBracket.indexOf(ch) >= 0) {
                    // if the stack is empty or top element doesn't match, return false
                    if (traceBracket.isEmpty()) {
                        return false;
                    }
                    //Pop the element and check if it matches the current closing bracket
                    char topElement = traceBracket.pop();
                    if(!isMatchingPair(topElement, ch)) {
                        return false;
                    }
                }
            }
            return traceBracket.isEmpty();

        }

        static boolean isMatchingPair(char open, char close) {
            return (open == '(' && close == ')') ||
                    (open == '{' && close == '}')  ||
                    (open == '[' && close == ']') ;
        }
    }

    //using Hashset for optimized approach

    static class UsingHashSet {
        static boolean isBalanced(String s) {

            // Use HashSets to store opening and closing brackets for O(1) lookups
            // Opening and closing brackets sets
            HashSet<Character> openingBracket = new HashSet<>(Set.of('(', '{', '['));
            HashSet<Character> closingBracket = new HashSet<>(Set.of(')', '}', ']'));

            // Stack to keep track of the opening brackets
            Stack<Character> traceBracket = new Stack<>();

            // Traverse the string character by character
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);  // Get the current character

                // If it's an opening bracket, push it onto the stack
                if (openingBracket.contains(ch)) {
                    traceBracket.push(ch);
                }
                // If it's a closing bracket, check for matching opening bracket
                else if (closingBracket.contains(ch)) {
                    // If the stack is empty or top element doesn't match, return false
                    if (traceBracket.isEmpty()) {
                        return false;  // There's no corresponding opening bracket
                    }
                    char topElement = traceBracket.pop();
                    if (!isMatchingPair(topElement, ch)) {
                        return false;  // Mismatch in bracket pairs
                    }
                }
            }

            // If the stack is empty, all opening brackets were matched correctly
            return traceBracket.isEmpty();
        }
        static boolean isMatchingPair(char open, char close) {
            return (open == '(' && close == ')') ||
                    (open == '{' && close == '}') ||
                    (open == '[' && close == ']');
        }
    }
}
