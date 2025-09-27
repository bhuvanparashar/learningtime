package com.bparashar.learningtime.advanced.streamstime.challengesbyself;

import java.util.Random;

public record SeatsForStreamTerminal(char rowMarker, int seatNumber, boolean isReserved) {
    public SeatsForStreamTerminal(char rowMarker, int seatNumber) {
        this(rowMarker, seatNumber, new Random().nextBoolean());
    }
}
