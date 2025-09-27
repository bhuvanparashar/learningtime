package com.bparashar.learningtime.advanced.streamstime.StreamingStudents;

public class MainForStudentAndCourse {
    public static void main(String[] args) {
        Course pymc = new Course("PYMC", "Python Masterclass");
        Course jmc = new Course("JMC", "Java Masterclass");
        Student bhuvan = new Student("IN", 2018, 20, "M", true, jmc, pymc);
        System.out.println(bhuvan);
        bhuvan.watchLecture("JMC", 10, 5, 2019);
        bhuvan.watchLecture("PYMC", 7, 7, 2020);
        System.out.println(bhuvan);
    }
}
