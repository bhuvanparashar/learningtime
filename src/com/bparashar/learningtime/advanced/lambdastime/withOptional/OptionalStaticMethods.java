package com.bparashar.learningtime.advanced.lambdastime.withOptional;

import java.util.Optional;

public class OptionalStaticMethods {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(getName());

        // Using ifPresent() to print value if it's present
        name.ifPresent(n -> System.out.println("Hello, " + n));  // This only runs if name is not null

        // Using orElse() to provide a default value if Optional is empty
        String greeting = name.orElse("Guest");
        System.out.println("Welcome, " + greeting);

        Optional<String> upperCaseName = name.map(String::toUpperCase);
        upperCaseName.ifPresent(n -> System.out.println("UpperCaseName : " +n));

        String fallBackGreeting = name.orElseGet(() -> "Fallback Guest");
        System.out.println("Fallback greeting : " +fallBackGreeting);

        try {
            String nameOrException = name.orElseThrow(() -> new IllegalArgumentException("Name is missing"));
            System.out.println("Name : " +nameOrException);
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    public static String getName() {
        return "Bhuvan Parashar";
    }
}
