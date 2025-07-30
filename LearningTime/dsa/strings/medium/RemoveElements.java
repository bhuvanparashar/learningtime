package Test.Interview;

import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {

//   input = "abcde"
//   ouput = "abde"
//   remove the odd elements if it is an c

//        1-traverse the string by converting it into the charArray
//        2-Check the value at the odd indexes and then check if it's c.
//        3-remove c and print the new string.

        String input = "abcdesadfjlkckjsdckjewlkjc";
        char[] charArray = input.toCharArray();
        StringBuilder updatedString = new StringBuilder();

        for(int i = 0; i<charArray.length; i++) {
            if(i % 2 == 0 && charArray[i] == 'c') {
                continue;
            }
            updatedString.append(charArray[i]);
        }
        System.out.println(updatedString);
        System.out.println("-----------------");
        withoutAnyContinueOrBreakStatement(input);
    }

    //another way
    public static void removeStringElemntUsingPurelyStringMethods(String str) {
        String output = "";
        for(int i=0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if( i % 2 == 0 && ch == 'c') {
                continue;
            }
            output = output.concat(String.valueOf(ch));
//          Strings in Java are immutable, so this operation returns a new string, not a modified one. That’s why we have to reassign it.
        }
        System.out.println(output);
    }

    public static void removeStringElemntLessEfficientButFun(String str) {
        for(int i=0; i < str.length(); i++) {
            if(i % 2 == 0 && str.charAt(i) == 'c') {
                str = str.substring(0, i) + str.substring(i+1);
                    break;
                //    You need to be careful if you want to do multiple removals, since string length/indexes shift.
            }
        }
        System.out.println(str);
    }

    public static void usingStreams(String input) {
        String output = IntStream.range(0, input.length()) //	Create a stream of indices
                .filter(i -> !(i % 2 != 0 && input.charAt(i) == 'c')) //remove unwanted 'c's at odd indices
                .mapToObj(i -> String.valueOf(input.charAt(i))) //Convert each remaining char to String
                .reduce("", String::concat); //Join all strings into one result
        System.out.println(output);
    }

    public static void withoutAnyContinueOrBreakStatement(String input) {
        String output = "";
        for(int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if(!(i % 2 != 0 && ch == 'c')) {
                output += ch;
            }
        }
        System.out.println(output);
    }
}