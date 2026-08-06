package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class TraversalInQueues {
    static void main() {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        display(q);
    }
    static void display(Queue<Integer> q){
        int n =  q.size();
        for(int i = 1; i<=n; i++){
            int t =  q.poll();
            System.out.print(t + " ");
            q.add(t);
        }
//        int c = 0;
//        while(c != n){
//            int a = q.remove();
//            System.out.print(a + " ");
//            q.add(a);
//            c++;
//        }
        System.out.println();
    }
}
