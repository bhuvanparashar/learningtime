package com.bparashar.learningtime.fundamentals.learning.java.betdev.domain;

import java.util.Comparator;

public class Employee {

    public static class EmployeeComparator <T extends  Employee> implements Comparator<Employee> {

        private String sortType;

        public EmployeeComparator(String sortType) {
            this.sortType = sortType;
        }

        public EmployeeComparator() {
            this("name");
        }

        @Override
        public int compare(Employee o1, Employee o2) {
            System.out.printf("Comparing %s and %s%n", o1, o2); //for DEB
            int result; //for DEB
//        return o1.yearStarted - o2.yearStarted;
//        but do use the field yearStarted we either need to change the access modifier or create a getter for it.
            if (sortType.equalsIgnoreCase("yearStarted")) {
                result = o1.yearStarted - o2.yearStarted;
            } else {
                result = o1.name.compareTo(o2.name);
            }
            System.out.printf("Comparison result (before reversing): %d%n", result); //forDEB
            return result;  // The reversed comparator will invert this later
        }
    }
    private int employeeId;
    private String name;
    private int yearStarted;

    public Employee(int employeeId, String name, int yearStarted) {
        this.employeeId = employeeId;
        this.name = name;
        this.yearStarted = yearStarted;
    }

    public Employee() {
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "%d %-8s %d".formatted(employeeId, name, yearStarted);
    }
}
