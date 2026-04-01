package Basic_Sorting;

import java.lang.reflect.Array;
import java.util.Collections;

public class SelectionSort {
    static void main() {
        int[] arr = {7,3,4,7,8,1};
        int n = arr.length;
        print(arr);
        //Selection Sort
        for(int i = 0; i<n-1; i++){
            int min = Integer.MAX_VALUE;
            int a = -1;
            for(int j = i; j<n; j++){
                if(arr[j]<min){
                    min = arr[j];
                    a = j;
                }
            }
            // swap
                    int temp = arr[i];
                    arr[i] = arr[a];
                    arr[a] = temp;

            print(arr);
        }
        // print(arr);

        //By largest number
//        for (int i = n-1; i>=0 ; i--) {
//            int max = Integer.MIN_VALUE;
//            int a = -1;
//            if(isSorted(arr,n)) break;
//            for (int j = i; j>=0; j--) {
//                if (arr[j] > max) {
//                    max = arr[j];
//                    a = j;
//                }
//            }
//            // swap
//            int temp = arr[a];
//            arr[a] = arr[i];
//            arr[i] = temp;
//
//            print(arr);
//        }

    }

    public static boolean isSorted(int[] arr, int n){
        for(int i = 0; i<n-1; i++){
            if(arr[i]>arr[i+1]) return false;
        }
        return true;
    }
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

}