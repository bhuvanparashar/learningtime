package com.bparashar.learningtime.advanced.streamstime.basics;

import streamstime.challengesbyself.SeatsForStreamTerminal;

import java.util.Arrays;
import java.util.stream.IntStream;

public class TerminalOps {
    public static void main(String[] args) {
        var result = IntStream
                .iterate(0, i -> i <= 1000, i -> i + 3)
                .summaryStatistics();
        System.out.println("Result : " + result);

        var leapYearData = IntStream
                .iterate(2000, i -> i <= 2025, i -> i + 1)
                .filter(i -> i % 4 == 0)
                .peek(System.out::println)
                .summaryStatistics();
        System.out.println("Leap Year Data  = " + leapYearData);

        SeatsForStreamTerminal[] seats = new SeatsForStreamTerminal[100];
        Arrays.setAll(seats, i -> new SeatsForStreamTerminal((char) ('A' + i / 10), i % 10 + 1));
//        Arrays.asList(seats).forEach(System.out::println);

        long reservationCount = Arrays
                .stream(seats)
                .filter(SeatsForStreamTerminal::isReserved)
                .count();
        System.out.println("reseverationCount : " + reservationCount);

        boolean hasBookings = Arrays
                .stream(seats)
                .anyMatch(SeatsForStreamTerminal::isReserved);
        System.out.println("hasBookings : " + hasBookings);

        boolean fullyBooked = Arrays
                .stream(seats)
                .allMatch(SeatsForStreamTerminal::isReserved);
        System.out.println("fullyBooked : " + fullyBooked);

        boolean eventWashedout = Arrays
                .stream(seats)
                .noneMatch(SeatsForStreamTerminal::isReserved);
        System.out.println("eventWashedout : " + eventWashedout);
    }
}
