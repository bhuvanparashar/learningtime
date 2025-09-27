package com.bparashar.learningtime.advanced.lambdastime.concepts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FunctionInterface {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of("alpha", "bravo",
                "charlie", "delta"));

        // Printing original list
        for (String s : list) {
            System.out.println(s);
        }

        list.replaceAll(s -> s.charAt(0) + " - " + s.toUpperCase()); //replaceAll uses UnaryOperator Functional Interface
        System.out.println("-------------");
        list.forEach(s -> System.out.println(s));

        System.out.println("-------------");
        String[] emptyStrings = new String[10];
        System.out.println(Arrays.toString(emptyStrings)); //an empty array of string with null references
        Arrays.fill(emptyStrings, ""); //filling up the Array elements as the empty strings.
        System.out.println(Arrays.toString(emptyStrings));

        Arrays.setAll(emptyStrings, (i) -> "" + (i+1) + ".  ");
        System.out.println(Arrays.toString(emptyStrings));

        Arrays.setAll(emptyStrings, (i) -> "" + (i+1) + ".  "
        + switch (i) {
                    case 0 -> "one";
                    case 1 -> "two";
                    case 2 -> "three";
                    default -> "";
                }
        );
        System.out.println(Arrays.toString(emptyStrings));
    }
}
