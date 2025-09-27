package com.bparashar.learningtime.advanced.lambdastime.withOptional;

import java.util.Optional;

public class OptionalIntro {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(getName());
        name.ifPresent( n -> System.out.println("Hello " +n));

        String greeting = name.orElse("Guest");
        System.out.println("Welcome " +greeting);
    }
    public static String getName() {
        return null;
    }
}
