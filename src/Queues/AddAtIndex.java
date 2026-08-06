package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class AddAtIndex {
    static void main() {
        Queue<Integer> q = new LinkedList<Integer>();
        q.add(10); q.add(20);  q.add(30); q.add(40); q.add(50);
        System.out.println(q);
        int n = q.size();
        int idx = 2;

        // Add at index
//        for(int i = 0; i < idx; i++)  q.add(q.remove());
//        q.add(60);
//        for(int i = idx; i<n; i++) q.add(q.remove());
//        System.out.println(q);

        // peek at index
//        for (int i = 0; i < idx; i++) q.add(q.remove());
//        System.out.println(q.peek());
//        System.out.println(q);
//        for(int i = idx; i < n; i++) q.add(q.remove());
//        System.out.println(q);

        // remove at index
        for (int i = 0; i < idx; i++) q.add(q.remove());
        q.remove();
        System.out.println(q);
        for(int i = idx+1; i < n; i++) q.add(q.remove());
        System.out.println(q);

    }
}
