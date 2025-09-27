package com.bparashar.learningtime.advanced.streamstime.challengesbyself;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Stream;

public class TheBingoProblem_Tims_Soln {

    static int counter = 0;

    public static void main(String[] args) {
        int seed = 1;
        var streamB = Stream.iterate(1, n -> n <=15, n -> n+1)  //first way.
                .map(i -> "B" +i);

        seed += 15;
        var streamI = Stream.iterate(seed, i -> i+1) //iterate() without Predicate was the second way.
                        .limit(15)
                                .map(i -> "I" + i);
        seed += 15;
        int nSeed = seed;
        String[] nLabels = new String[15];
        Arrays.setAll(nLabels, i -> "N"+ (nSeed + i)); //third way
        var streamN = Arrays.stream(nLabels);

        seed +=15;
        //fourth way
        var streamG = Stream.of("G46", "G47", "G48", "G49", "G50", "G51", "G52", "G53", "G54", "G55", "G56","G57", "G58", "G59", "G60");

        seed +=15;
        int rSeed = seed;
        //fifth way by using generate() with a static method and a limiting operation
        var streamO = Stream.generate(TheBingoProblem_Tims_Soln::getCounter)
                        .limit(15)
                                .map(i -> "O" + (rSeed + i));


        var streamBI = Stream.concat(streamB, streamI);
        var streamNG = Stream.concat(streamN, streamG);
        var streamBing = Stream.concat(streamBI, streamNG);
        Stream.concat(streamBing, streamO)
                                .forEach(System.out::println);
        System.out.println("-----------------------------");

        //another way - sixth way by using generate() with Lambda function and distinct operation
        Stream.generate( () -> new Random().nextInt(rSeed, rSeed+15))
                .distinct()
                .limit(15)
                .map(i -> "O" + i)
                .sorted()
                .forEach(System.out::println);

    }
    private static int getCounter() {
        return  counter++;
    }
}
