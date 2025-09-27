package com.bparashar.learningtime.collections.list;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListInterface {
    public static void main(String[] args) {

        var placesToVisit = new LinkedList<String>();
        placesToVisit.add("Faridabad");
        placesToVisit.add(0, "Gurugram");
        System.out.println(placesToVisit);

        addMoreElements(placesToVisit);
        System.out.println(placesToVisit);
//        removeElements(placesToVisit);
//        System.out.println(placesToVisit);
//        gettingElements(placesToVisit);
//        printItinerary(placesToVisit);
        //printItineraryTwo(placesToVisit);
        //printItinerary3(placesToVisit);
        //testIterator(placesToVisit);
        testListIterator(placesToVisit);
    }

    private static void addMoreElements(LinkedList<String> list) {
        list.addFirst("Mussoorie");
        list.addLast("Kashmir");
        //Queue methods
        list.offer("Ladakh");
        list.offerFirst("Delhi");
        list.offerLast("Chandigarh");
        //Stack methods
        list.push("Srinagar");

        //thus a list.linkedlist.LL can be used as different types of data colllections like
        //queue, stack, a list, a double ended queue

    }

    private static void removeElements(LinkedList<String> list) {
        list.remove(4);
        list.remove("Chandigarh");
        String p1 = list.remove(); //first element got removed.
        System.out.println(p1 + " was removed.");
        String p2 = list.removeFirst(); //second element got removed.
        System.out.println(p2 + " was removed.");
        String p3 = list.removeLast(); //last element got removed.
        System.out.println(p3 + " was removed.");
        //Queue/deque methods
        String p4 = list.poll(); //first element got removed.
        System.out.println(p4 + " was removed.");
        String p5 = list.pollFirst(); //second element got removed.
        System.out.println(p5 + " was removed.");
        String p6 = list.pollLast(); //last element got removed.
        System.out.println(p6 + " was removed.");

        //Stack methods
        list.push("Faridabad");
        list.push("Gurugram");
        System.out.println(list);
        String p7 = list.pop();
        System.out.println(p7 + "was removed");
        System.out.println(list);
    }

    private static void gettingElements(LinkedList<String> list) {
        System.out.println("Retrieved Elements: " + list.get(4));

        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());

        System.out.println("Mussorie is at the position: " + list.indexOf("Mussoorie"));
        System.out.println("Srinagar is at the position: " + list.lastIndexOf("Srinagar"));

        //queue retrievel method
        System.out.println("Element from element() of Queue: " + list.element());
        //stack retrieval methods
        System.out.println("Element from peek() : " + list.peek());
        System.out.println("Element from peekFirst() : " + list.peekFirst());
        System.out.println("Element from peekLast() : " + list.peekLast());
    }

    //now coming to traversal part of the list
    public static void printItinerary(LinkedList<String> list) {
        System.out.println("Trip starts at : " + list.getFirst());
        for (int i = 1; i < list.size(); i++) {
            System.out.println("---> From : " + list.get(i - 1) + " to " + list.get(i));
        }
        System.out.println("Trip ends at : " + list.getLast());
    }

    public static void printItineraryTwo(LinkedList<String> list) {
        System.out.println("Trip starts at : " + list.getFirst());
        String previousTown = list.getFirst();
        for (String town : list) {
            System.out.println("---> From : " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip ends at : " + list.getLast());
    }

    //using ListIterator
    public static void printItinerary3(LinkedList<String> list) {
        System.out.println("Trip starts at : " + list.getFirst());
        String previousTown = list.getFirst();
        ListIterator<String> iterator = list.listIterator(1);
        while (iterator.hasNext()) {
            var town = iterator.next();
            System.out.println(" ---> From : " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip ends at : " + list.getLast());
    }

    private static void testIterator(LinkedList<String> list) {
        var iterator = list.iterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
            if (iterator.next().equals("Chandigarh")) {
                iterator.remove();
                //list.iterator //it removes the first element from the list, however in Tim's code,
                //it was showing concurrent modification exception.
            }
        }
        System.out.println(list);
    }

    private static void testListIterator(LinkedList<String> list) {
        var iterator = list.listIterator();
        while (iterator.hasNext()) {
            // System.out.println(iterator.next());
            if (iterator.next().equals("Chandigarh")) {
                iterator.add("Nanital");
            }
        }
        while(iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
        System.out.println(list);
        var iterator2 = list.listIterator(3);
     //   System.out.println(iterator2.next());
        System.out.println(iterator2.previous());
    }
}
