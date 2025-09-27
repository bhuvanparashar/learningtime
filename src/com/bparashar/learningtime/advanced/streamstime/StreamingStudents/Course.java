package com.bparashar.learningtime.advanced.streamstime.StreamingStudents;

public record Course(String courseCode, String title, int lectureCount) {

    @Override
    public String toString() {
        return "%s %s".formatted(courseCode, title);
    }

    public Course {
        if(lectureCount <= 0) {
            lectureCount = 1;
        }
    }

    public Course(String courseCode, String title) {
        this(courseCode, title, 40);
    }
}
