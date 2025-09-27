package com.bparashar.learningtime.collections.list.linkedlist;

public class ReverseLL {
    static class ListNode {
        int val;
        ListNode next;
        ListNode (int x)
        {
            val = x;
        }
    }
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        ListNode next = null;

        while (current != null) {
            //save the next node
            next = current.next;
            //reverse the current node's pointer
            current.next = prev;
            //move previous to current
            prev = current;
            //move current to next node
            current = next;
        }

        return prev;
    }

    public static void main(String[] args) {

        // Sample LinkedList: 1 -> 2 -> 3 -> 4 -> null
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);

        ListNode reversedHead = reverseList(head);

        // Printing the reversed list
        while (reversedHead != null) {
            System.out.print(reversedHead.val + " -> ");
            reversedHead = reversedHead.next;
        }
        // Output: 4 -> 3 -> 2 -> 1 ->
    }
}
