package Heap;

import java.util.PriorityQueue;

public class PriorityQueueSTL {
    static void main() {
        // MinHeap
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10); pq.add(20); pq.add(-30);
        System.out.println(pq.peek());
        pq.add(35);
        System.out.println(pq.peek());
        for(int ele : pq){
            System.out.print(ele + " ");
        }
        System.out.println();
    }

}
