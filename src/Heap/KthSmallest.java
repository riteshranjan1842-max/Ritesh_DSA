package Heap;

import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallest {
    static void main() {
           int[] arr = {2,3,55,66,77,98,55,43,5,7};
        System.out.println(kthSmallest(arr, 4));
    }
    public static int kthSmallest(int[] arr, int k) {
        // maxHeap
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i < arr.length; i++){
            pq.add(arr[i]);
            if(pq.size() > k) pq.poll();
        }
        return pq.peek();
    }
}
