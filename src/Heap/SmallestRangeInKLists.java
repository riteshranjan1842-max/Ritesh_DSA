package Heap;

import java.util.ArrayList;
import java.util.PriorityQueue;
class Triplet implements Comparable<Triplet>{
    int ele;
    int row;
    int col;
    public Triplet(int ele, int row, int col) {
        this.ele = ele;
        this.row = row;
        this.col = col;
    }
    @Override
    public int compareTo(Triplet t) {
        return this.ele - t.ele;
    }
}
public class SmallestRangeInKLists {
    static void main() {

    }
    public ArrayList<Integer> findSmallestRange(int[][] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        PriorityQueue<Triplet> pq = new PriorityQueue<>();
        int k = arr.length;
        int n  = arr[0].length;
        int max =  Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
            max = Math.max(max, arr[i][0]);
            min = Math.min(min, arr[i][0]);
            pq.add(new Triplet(arr[i][0], i, 0));
        }
        int a = min, b = max; // [a,b] is the range
        while(true){
            Triplet top = pq.poll();
            int ele = top.ele;
            int row = top.row;
            int col = top.col;
            if(max-ele < b-a){
                a = ele;
                b = max;
            }
            if(col == n-1) break;
            int next = arr[row][col+1];
            max = Math.max(max, next);
            pq.add(new Triplet(next, row, col+1));
        }
        ans.add(a);
        ans.add(b);
        return ans;
    }
}
