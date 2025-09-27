package com.bparashar.learningtime.collections.list.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

record GroceryItem(String name, String type, int count) {
    public GroceryItem(String name) {
         this(name, "Dairy", 1);
    }
    @Override
    public String toString() {
        return String.format("%d %s in %s", count, name.toUpperCase(), type);
    }
}

public class GroceryArrayList {
    public static void main(String[] args) {
        GroceryItem[] groceryArray = new GroceryItem[3];
        groceryArray[0] = new GroceryItem("Milk");
        groceryArray[1] = new GroceryItem("Apples", "Produce", 6);
        groceryArray[2] = new GroceryItem("Oranges", "Produce", 5);
        System.out.println(Arrays.toString(groceryArray));

        ArrayList<GroceryItem> groceryList = new ArrayList<>();
        groceryList.add(new GroceryItem( "Milk"));
        groceryList.add(new GroceryItem("Butter"));
        groceryList.add(new GroceryItem("Apples", "Produces", 12));
        groceryList.add(new GroceryItem("Oranges", "Produces", 10));
        groceryList.add(0, new GroceryItem("Bananas", "Produces", 24)); //at index 0, the milk item is replaced with Bananas
        groceryList.set(1, new GroceryItem("Grapes", "Produces", 2)); //but if use set() instead of add(), it will replace the element instead of shifting it.
        //we can also use remove() for the purpose of removing the element from the AL.
        groceryList.remove(3);
        System.out.println(groceryList);

    }
}
