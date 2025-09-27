package com.bparashar.learningtime.advanced.streamstime.basics;

import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class IntermediateOps {
    public static void main(String[] args) {
        IntStream.iterate((int) 'A', i -> i <= (int) 'z', i -> i + 1)
                .filter(Character::isAlphabetic) //this method isAlphabetic takes an integer and returns a boolean which is on the Character Wrapper class
                //now let's say that we don't want the uppercase letters from A to E and for that we can use another filter method which is below
//                .filter(i -> Character.toUpperCase(i) > 'E')
                //we can also use the skip operation to skip first five elements of the Stream as shown below:
//                .skip(5)
                //or we can also use the below method instead of skip method.
//                .dropWhile(i -> i <= 'E') // but this is not dropping the lowercase letters from a to e, let's try with below statement
//                .dropWhile(i -> Character.toUpperCase(i) <= 'E') //and it is also giving the same output as previous statement, why? Here comes the
                //relevance of While word in the dropWhile(), it will drop the data until the condn becomes false.
//                .takeWhile(i -> i<'a')
                .map(Character::toUpperCase)
                .distinct()
                .forEach(d -> System.out.printf("%c ", d)) ;

        System.out.println("-----------------------------------");

        Random random = new Random();
        Stream.generate( () -> random.nextInt( (int) 'A', (int) 'Z' + 1))
                .limit(50)
//                .distinct()
                .sorted()
                .forEach(d -> System.out.printf("%c ", d)) ;
    }
}
