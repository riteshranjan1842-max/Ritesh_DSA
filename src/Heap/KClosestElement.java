package Heap;
import java.util.*;

class Pair implements Comparable<Pair>{
    int ele;
    int diff;
    Pair(int ele, int diff){
       this.ele = ele;
       this.diff = diff;
    }
    public int compareTo(Pair p){
        return Integer.compare(this.diff, p.diff);
    }
}
public class KClosestElement {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new ArrayList<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele : arr){
            pq.add(new Pair(ele,Math.abs(x-ele)));
        }
        while(k>0){
            Pair p = pq.poll();
            ans.add(p.ele);
            k--;
        }

        return ans;
    }
}
