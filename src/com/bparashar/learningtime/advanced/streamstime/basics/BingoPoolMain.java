package com.bparashar.learningtime.advanced.streamstime.basics;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BingoPoolMain {
    public static void main(String[] args) {

        //List of Strings representing Ball names in a Bingo Game.

        List<String> bingoPool = new ArrayList<>(75);
        int start = 1;
        for (char c : "BINGO".toCharArray()) {
            for (int i = start; i < (start + 15); i++) {
                bingoPool.add("" + c + i);
//                System.out.println("" + c +i);
            }
            start += 15;
        }
        Collections.shuffle(bingoPool);
        for (int i = 0; i < 15; i++) {
            System.out.println(bingoPool.get(i));
        }
        System.out.println("-----------------------");

//        List<String> firstOnes = bingoPool.subList(0,15);
        List<String> firstOnes = new ArrayList<>(bingoPool.subList(0,15));
        firstOnes.sort(Comparator.naturalOrder());
        firstOnes.replaceAll( s -> {
             if(s.indexOf('G') == 0 || s.indexOf("O") == 0) {
                 String updated = s.charAt(0) + "-" + s.substring(1);
                 System.out.println(updated + " ");
                 return updated;
             }
             return s;
        });
        System.out.println("\n---------------------------------------- ");

        for (int i = 0; i < 15; i++) {
            System.out.println(bingoPool.get(i));
        }
        System.out.println("-----------------------");
        var tempStream = bingoPool.stream()
                .limit(15)
                .filter(s -> s.indexOf('G') == 0 || s.indexOf("O") == 0)
                .map(s -> s.charAt(0) + "-" + s.substring(1))
                .sorted();
//                .forEach(s -> System.out.println(s + " "));
//        tempStream.forEach(s -> System.out.println(s + " ")); //We can also assign Stream to a different variable.
        System.out.println("\n---------------------------------------- ");
//        tempStream.forEach(s -> System.out.println(s.toLowerCase() + " ")); // giving the Error : stream has already been operated upon or closed
//        for (int i = 0; i < 15; i++) {
//            System.out.println(bingoPool.get(i));
//        }

        //Using Streams on Arrays and exploring some of the static methods.

        String[] strings = {"One", "Two", "Three"};
        var firstStream = Arrays.stream(strings)
                .sorted(Comparator.reverseOrder());
//                .forEach(System.out::println);


        var secondStream = Stream.of("Six", "Five", "Four")
                .map(String::toUpperCase);
//                .forEach(System.out::println);

        Stream.concat(secondStream, firstStream)
                .map(s -> s.charAt(0) + " - " +s)
                .forEach(System.out::println);

        //        The above code creates a map where each letter of "BINGO" is associated with a range of 15 sequential numbers.
        Map<Character, int[]> myMap = new LinkedHashMap<>();
        int bingoIndex = 1;
        for(char c : "BINGO".toCharArray()) {
            int[] numbers = new int[15];
            int labelNo = bingoIndex;
            Arrays.setAll(numbers, i -> i + labelNo);
            myMap.put(c, numbers);
            bingoIndex += 15; // The starting number for each letter's range increases by 15 after processing each character.
        }

            myMap.entrySet()
                    .stream()
                    .map(e -> e.getKey() + " has range: " + e.getValue()[0] + " - " +
                            e.getValue()[e.getValue().length - 1])
                    .forEach(System.out::println); //It then prints the range of numbers associated with each letter.

//       Other Stream lessons - for Infinite streams but with limit()

        Random random = new Random();
        Stream.generate(() -> random.nextInt(2))
                .limit(10)
                .forEach(s -> System.out.println(s + " "));

        System.out.println();

        IntStream.iterate(1, n -> n+1)
                .filter(BingoPoolMain::isPrime)
                .limit(20)
                .forEach(s -> System.out.println(s + " "));

        IntStream.iterate(1, n -> n+1) //one seed and second UnaryOperator
                .limit(100)
                .filter(BingoPoolMain::isPrime)
                .forEach(s -> System.out.println(s + " "));

        //overloaded version of iterate() that provides a finite stream
        IntStream.iterate(1, n -> n <= 100,n -> n+1) //one seed, then predicate, then UnaryOperator
//                .limit(100)
                .filter(BingoPoolMain::isPrime)
                .forEach(s -> System.out.println(s + " "));

        IntStream.range(1, 100) //second param is the upperbound (100 in this case) so it is not included.
                .filter(BingoPoolMain::isPrime)
                .forEach(s -> System.out.println(s + " "));

        IntStream.rangeClosed(1, 101) //if we also want to include the second param (101 in this case) then we should use rangeClosed().
                .filter(BingoPoolMain::isPrime)
                .forEach(s -> System.out.println(s + " "));
    }

    public static boolean isPrime(int wholeNumber) {
        if (wholeNumber <= 2) {
            return (wholeNumber == 2);
        }
        for (int divisor = 2; divisor < wholeNumber; divisor++) {
            if (wholeNumber % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
