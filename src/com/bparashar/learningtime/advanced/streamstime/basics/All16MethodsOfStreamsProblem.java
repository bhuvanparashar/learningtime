package com.bparashar.learningtime.advanced.streamstime.basics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class All16MethodsOfStreamsProblem {
    public static void main(String[] args) {
        List<Person> person = new ArrayList<>();
        person.add(new Person("Alice", 25, 55000));
        person.add(new Person("Bob", 34, 42000));
        person.add(new Person("Charlie", 19, 60000));
        person.add(new Person("David", 45, 75000));
        person.add(new Person("Eva", 29, 53000));
        person.add(new Person("Frank", 36, 45000));
        person.add(new Person("Grace", 32, 68000));
        person.add(new Person("Hannah", 40, 52000));
        person.add(new Person("Isaac", 50, 90000));
        person.add(new Person("Jack", 28, 46000));
        person.add(new Person("Kara", 24, 49000));
        person.add(new Person("Liam", 22, 55000));
        person.add(new Person("Mona", 30, 65000));
        person.add(new Person("Nina", 41, 47000));
        person.add(new Person("Oscar", 38, 71000));
        person.add(new Person("Paul", 26, 52000));
        person.add(new Person("Quincy", 33, 80000));
        person.add(new Person("Rita", 37, 48000));
        person.add(new Person("Sam", 23, 53000));

        // Step 1 to Step 9: Filtering and Transformations
        List<Person> transformedList = person.stream()
                .filter(p -> p.age >= 18)  // Filter out people below 18
                .filter(p -> p.salary >= 50000.00)  // Filter out people with salary < 50000
                .map(p -> new Person(p.name, (int) Math.sqrt(p.age), p.salary))  // Square the age
                .sorted(Comparator.comparingInt(p -> p.age))  // Sort by squared age
                .skip(2)  // Skip the first 2 people
                .limit(5)  // Limit the list to the next 5 people
                .map(p -> new Person(p.name.toUpperCase(), p.age, p.salary))  // Convert all names to uppercase
                .map(p -> new Person(p.name, p.age, p.salary * 1.20))  // Increase salary by 20%
//                .sorted(Comparator.comparingDouble(p -> p.getSalary()).reversed())  // Sort by salary in descending order
                .collect(Collectors.toList());  // Collect the results into a list

        // Step 10 to Step 12: Using Match Operations
        boolean anyStartsWithA = transformedList.stream()
                .anyMatch(p -> p.name.startsWith("A"));  // Check if any name starts with "A"
        boolean allSalaryGreaterThan50K = transformedList.stream()
                .allMatch(p -> p.salary > 50000.00);  // Check if all salaries are > 50,000
        boolean noneYoungerThan30 = transformedList.stream()
                .noneMatch(p -> p.age < 30);  // Check if no one is younger than 30

        // Step 13: Map the Person objects to a string of their name and age
        List<String> nameAndAgeStrings = transformedList.stream()
                .map(p -> p.name + " " + p.age)  // Map to a string like "John 25"
                .collect(Collectors.toList());  // Collect the results into a list

        // Step 14: Join all the name and age pairs into one string separated by commas
        String joinedNamesAndAges = transformedList.stream()
                .map(p -> p.name + " " + p.age)  // Map to a string like "John 25"
                .collect(Collectors.joining(", "));  // Collect into a single string

        // Step 15: Reduce the stream to a total sum of all salaries
        double totalSalary = transformedList.stream()
                .mapToDouble(p -> p.salary)  // Map to double stream for salary
                .reduce(0.0, (total, salary) -> total + salary);  // Reduce to sum of all salaries

        // Print the results (optional)
        System.out.println("Any name starts with 'A': " + anyStartsWithA);
        System.out.println("All salaries greater than 50,000: " + allSalaryGreaterThan50K);
        System.out.println("No one is younger than 30: " + noneYoungerThan30);
        System.out.println("Name and Age Pairs: " + nameAndAgeStrings);
        System.out.println("Joined Name and Age: " + joinedNamesAndAges);
        System.out.println("Total Salary: " + totalSalary);
    }


    // Person class definition
    public static class Person {
        String name;
        int age;
        double salary;

        Person(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

        // Getter for salary
        public double getSalary() {
            return salary;
        }

        // Override toString() for easy printing (optional)
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + ", salary=" + salary + "}";
        }
    }
}
