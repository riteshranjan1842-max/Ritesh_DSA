package Basic_Sorting;


import java.util.ArrayList;
import java.util.Arrays;

public class CommonElement {
    static void main() {
        int[] a = {6,8,3,9};
        int[] b = {6,8,8};
        ArrayList<Integer> list = new ArrayList<>();
     //   int l = (a.length > b.length) ? b.length : a.length;
        Arrays.sort(a);
        Arrays.sort(b);
        int i = 0; int j = 0;
       while(i<a.length && j<b.length) {
           if (a[i] == b[j]){
               list.add(a[i]);
               i++;
               j++;}
           else if (a[i] < b[j]) i++;
           else j++;
       }
        for (int k = 0; k < list.size(); k++) {
            System.out.print(list.get(k) + " ");
        }
        System.out.println();
    }
//    public static boolean isPresent(int n, int[] arr){
//        for(int i = 0; i<arr.length; i++){
//            if(n==arr[i]) return true;
//        }
//        return false;
//    }
//    public static int[] Sorted(int[] arr){
//        int n = arr.length;
//        for(int i = 0; i<n-1; i++){
//            for(int j = i; j<n; j++){
//                if(arr[i]>arr[j]){
//                    int temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//        return arr;
//    }
}
