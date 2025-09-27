package com.bparashar.learningtime.collections.list.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MoreOnArrayList {
    public static void main(String[] args) {
        String[] groceryItems = {"apples", "oranges", "bananas", "milk", "butter"};
        List<String> list = List.of(groceryItems);

        //this method converted the array of string elements into the list of the string elements.
        System.out.println(list);
        System.out.println(list.getClass().getName()); //to check whether the list is immutable or not. It is found out that is immutable.

        //converting the immutable list to the mutable list using ArrayList
        ArrayList<String> groceries = new ArrayList<>(list);
        groceries.add("yogurt");
        System.out.println(groceries);

        ArrayList<String> nextList = new ArrayList<>(
                List.of("pickles", "mustard", "honey", "cheese"));
        System.out.println(nextList);

        groceries.addAll(nextList);
        System.out.println(groceries);

        // Overall, the code illustrates how to use List.of() to create an immutable list
        // and convert it to a mutable ArrayList, as well
        // as perform modifications on mutable lists.
        // It also demonstrates combining multiple lists using the addAll() method.

        System.out.println("Fourth item in the list is ---> " +groceries.get(3));
        if(groceries.contains("mustard")) {
            System.out.println("List contains Mustard");
        }
        if(groceries.contains("spinach")){
            System.out.println("List contains Spinach");
        }
        groceries.add("yogurt");
        System.out.println("first = " +groceries.indexOf("yogurt"));
        System.out.println("last = " +groceries.lastIndexOf("yogurt"));

        //removing an element
        System.out.println(groceries);
        groceries.remove(1);
        System.out.println(groceries);
        groceries.remove("yogurt");
        System.out.println(groceries);

        groceries.removeAll(List.of("apples", "eggs"));
        System.out.println(groceries);

        groceries.retainAll(List.of("bananas", "milk", "pickles", "mustard"));
        System.out.println(groceries);

        groceries.clear();
        System.out.println(groceries);
        System.out.println("isEmpty = " +groceries.isEmpty());


        //adding elements to the list using addAll() and one using Arrays Helper Class method.

        groceries.addAll(List.of("apples", "milk", "honey", "mustard", "cheese"));
        groceries.addAll(Arrays.asList("eggs", "pickles", "Spinach", "Coffee"));
        System.out.println(groceries);

        //let's sort the list now.
        groceries.sort(Comparator.naturalOrder());
        System.out.println(groceries);

        groceries.sort(Comparator.reverseOrder());
        System.out.println(groceries);

        //So below we are passing a new String array, to the toArray(), which is initialized to
        //the type and size we want to the returned array to be. In this case, we want an array
        //that has the same size and type as our list.

        //The above info can be useful in the case where we want to pass the data as an array, to
        //method that accepts arrays, rather than lists.
        var groceryArray = groceries.toArray(new String[groceries.size()]);
        System.out.println(Arrays.toString(groceryArray));
    }
}
