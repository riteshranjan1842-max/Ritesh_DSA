package Heap;

import java.util.Arrays;

class Heap{
    int[] arr;
    int idx = 1;
    int peek(){
        if(idx == 1){
            System.out.println("Heap is empty"); return -1;
        }
        return arr[1];
    }
    void add(int ele){
        if(idx == arr.length){
            System.out.println("Heap is full");
            return;
        }
         arr[idx++] = ele;
         int root = idx-1;
         // rearrangement
        while(root != 1){
             int parent = root/2;
             if(arr[root] < arr[parent]){
                 int temp = arr[root];
                 arr[root] = arr[parent];
                 arr[parent] = temp;
                 root /= 2;
             }
             else break;
        }

    }
    int remove(){
        if(idx == 1){
            System.out.println("Heap is empty"); return -1;
        }
        int min = arr[1];
        arr[1] = arr[idx-1];
        idx--;
        // rearrangement
        int root = 1;
        while(root <= size()){
              int left = 2*root;
              int right = 2*root + 1;
              int leftVal = (left<=size()) ? arr[left] : Integer.MAX_VALUE;
              int rightVal = (right<=size()) ? arr[right] : Integer.MAX_VALUE;
              if (arr[root] < leftVal && arr[root] < rightVal) break;
              else{
                  if(leftVal < rightVal){ // left child se swap karna h
                      int temp = arr[left];
                      arr[left] = arr[root];
                      arr[root] = temp;
                      root = left;
                  }
                  else{ // right child se swap karna h
                      int temp = arr[right];
                      arr[right] = arr[root];
                      arr[root] = temp;
                      root = right;
                  }

            }
        }
       return min;
    }
    void display(){
        for(int i = 1; i < idx; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    int size(){
        return idx-1;
    }
    Heap(int capacity){
        arr = new int[capacity + 1];
        Arrays.fill(arr, Integer.MAX_VALUE);
    }

}
public class MinHeapImplementation {
    static void main() {
        Heap h = new Heap(10);
        h.add(10); h.add(15); h.add(8); h.add(9); h.add(4); h.display();
        h.add(15); h.add(-5); h.add(99); h.add(44); h.add(6); h.display();
        h.add(77);
    }
}
