package com.bparashar.learningtime.advanced.streamstime.challengesbyself;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class TheBingoProblem_My_Soln {
    public static void main(String[] args) {

        List<String> bingo1 = new ArrayList<>(15);
        int start = 1;
//        for (char c : "BINGO".toCharArray()) {

        //using the simple for loop without using Stream API
        for (int i = start; i < (start + 15); i++) {
            bingo1.add("B" + i);
//            for (String element : bingo1) {
//                System.out.println(element);
//            }
        }

        //second way is to use Map along with the setAll() of Arrays - a little complicated
        Map<Character, String[]> bingo2 = new LinkedHashMap<>(); //created a new map in which we declared the type of Key and Value
        int bingo2Index = start + 15; //initialized bingo2Index var.
        String[] numbers = new String[15]; //created an array of String type of size 15
        int labelNo = bingo2Index;
        Arrays.setAll(numbers, i -> "I" + labelNo); //called setAll() on arrays.
        bingo2.put('I', numbers);

//        To print each element of the bingo2 map's array values, I need to iterate over the map and
//        then iterate over the arrays stored in each map entry.
//        System.out.println("\nElements of bingo2:");
        for (Map.Entry<Character, String[]> entry : bingo2.entrySet()) {
//            System.out.println("Label: " + entry.getKey());
//            String[] valueArray = entry.getValue();
//            for (String num : valueArray) {
//                System.out.println(num);
//            }
        }
//        char bingo3 = 'N';
        AtomicInteger bingo3Index = new AtomicInteger(bingo2Index + 15);
        var bingo3 = Stream.generate( () -> "N" + bingo3Index.getAndIncrement())
                .limit(15);
//                .forEach(System.out::println);

        int bingo4Index = bingo2Index+30;
        var bingo4 = Stream.iterate(bingo4Index, i -> i+1)
                .map(i -> "G" +i)
                .limit(15);
//                .forEach(s -> System.out.println(s + " "));

        int bingo5Index = bingo4Index+15;
        var bingo5 = Stream.iterate(bingo5Index, i -> i+1)
                .map(i -> "O" +i)
                .limit(15);
//                .forEach(s -> System.out.println(s + " "));

        Stream.concat(
                Stream.concat(
                        Stream.concat(bingo1.stream(), Arrays.stream(bingo2.get('I'))),
                        bingo3
                ),
                Stream.concat(bingo4, bingo5)
        ).forEach(System.out::println);
    }
}
