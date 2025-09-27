package com.bparashar.learningtime.advanced.streamstime.basics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamOnPersonObj {
    public static void main(String[] args) {
        List<Person> person = new ArrayList<>();
        person.add(new Person("Bhuvan", 12));
        person.add(new Person("Kajal", 16));
        person.add(new Person("Vimal", 18));
        person.add(new Person("Pankaj", 20));
        person.add(new Person("Avneet", 22));


//        Sort the remaining people by age in ascending order.
//                Extract just the names of the remaining people.
//                Join all the names into a single string, separated by commas.

        String result = person.stream()
                // Step 1: Filter out people who are younger than 18
                .filter(p -> p.age>=18)
                // Step 2: Sort by age in ascending order
                .sorted(Comparator.comparingInt(p -> p.age))
                // Step 3: Extract just the names
                .map(p -> p.name)
                // Step 4: Join names into a single string, separated by commas
                .collect(Collectors.joining(", "));
        System.out.println(result);
    }

    public static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
}
