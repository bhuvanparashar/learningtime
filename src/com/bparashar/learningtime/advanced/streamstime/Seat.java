package com.bparashar.learningtime.advanced.streamstime;

import java.util.Comparator;
import java.util.stream.Stream;

public record Seat(char rowMarker, int seatNumber, double price) {

    public Seat(char rowMarker, int seatNumber) {
        this(rowMarker, seatNumber,
                rowMarker > 'C' && (seatNumber <= 2 || seatNumber >= 9) ? 50 : 75);
    }

    @Override
    public String toString() {
        return "%c%03d %.0f".formatted(rowMarker, seatNumber, price);
    }

    public static void main(String[] args) {
        int maxSeats = 100;
        int seatsInRow = 10;
        var stream = Stream.iterate(0,  i -> i < maxSeats ,i -> i+1)
                .map(i -> new Seat ((char) ('A' + i / seatsInRow), i % seatsInRow + 1))
//                        .map(StreamsTime.Seat::price); OR
//                .mapToDouble(StreamsTime.Seat::price)
//                .boxed()
//                .map("%.2f"::formatted);
//                        .mapToObj("%.2f"::formatted);

                //now understanding the peek() which is generally used for debugging purposes  and it is also an intermediate operation.
                .skip(5)
                .limit(10)
                .peek(s -> System.out.println("---> " +s))
                //understanding the usage of sorted() with Comparator as this record doesn't implement Comparable.
                .sorted(Comparator.comparing(Seat::price).thenComparing(Seat::toString));


        stream.forEach(System.out::println);
    }
}
