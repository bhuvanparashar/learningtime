package com.bparashar.learningtime.collections.list.linkedlist;

public class LinkedListUtilMethods {

    Node head;
    class Node {
        String data;
        Node next;

        Node (String data) {
            this.data = data;
            this.next = null; //whenever we make new node, it should always be null.
        }
    }

    //add operation - two types: add first and add last.
    public void addFirst(String data) {
        Node newNode = new Node(data);
        if(head==null) {
            head = newNode; //assigning the newNode to head var.
            return; //and we return
        }
        newNode.next = head; //if newNode is not null, then we point our next of newNode to head. (previously designed first element)
        head = newNode; //and assign newNode will now become head.
    }

    public void addLast(String data) {

        Node newNode = new Node(data);
        if(head==null) {
            head = newNode; //assigning the newNode to head var.
            return; //and we return
        }
        Node currNode = head;
        while(currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }
    // print method
    public void printList() {
        if (head == null) {
            System.out.println("The List is empty!");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            while (currNode != null) {
                System.out.println(currNode.data + " -> ");
                currNode = currNode.next;
            }
            System.out.println("NULL");
        }
    }

    public void deleteFirst() {

    }
// corner cases in programming is - different than normal case. Like 
    public static void main (String[]args){

       // list.linkedlist.LL list = null;
        //we gonna perform four operations in our Linked List.
        //Insert list.linkedlist.LL
        //Size check of list.linkedlist.LL
        //Delete list.linkedlist.LL
        //Print list.linkedlist.LL
        LinkedListUtilMethods list = new LinkedListUtilMethods();
        list.addFirst("a");
        list.addFirst("is");
        list.addLast("list");
        list.addFirst("This");
        list.printList();

    }

}
