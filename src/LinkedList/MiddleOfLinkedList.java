package LinkedList;

import java.util.LinkedList;

public class MiddleOfLinkedList {
    static void main() {
        Linkedlist list = new Linkedlist();
        list.addAtHead(10);
        list.addAtHead(20);
        list.addAtHead(30);
        list.addAtHead(40);
        list.addAtHead(50);
        list.addAtHead(60);
        System.out.println(getMiddle(list.head));
    }
    public static int getMiddle(Node head) {





        // Method 1.       // this is not a one pass solution
        int count = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        temp = head;
        for (int i = 1; i <= count / 2 ; i++) {
            temp = temp.next;
        }
        return temp.val;
    }
}
