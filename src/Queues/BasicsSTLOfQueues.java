package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class BasicsSTLOfQueues {
    static void main() {
        Queue<Integer> q = new LinkedList<>(); // or ArrayDeque<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(50);
        System.out.println(q); // nakli printing
        q.remove();
        System.out.println(q + " " + q.size());
        System.out.println(q.remove()  + " " + q.peek());
        System.out.println(q);
    }
}
