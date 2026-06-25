package Recursion;

public class MergeSort {
    static void main() {
        int[] arr = {5,2,8,4,1,6,7,3};
        mergeSort(arr);
        print(arr);
    }
    public static void mergeSort(int[] arr) {
        // Step 1 : Create 2 empty arrays of n/2 and n-n/2
        int n = arr.length;
        if(n==1) return; // 1 length array is sorted
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        // Step 2 : Copy-paste arr into a and b
        int idx = 0; //idx travel karega arr pe
        for(int i = 0; i<a.length; i++){
            a[i] = arr[idx++];
        }
        for(int i = 0; i<b.length; i++){
            b[i] = arr[idx++];
        }
        // Step 3 : Magic
        mergeSort(a);
        mergeSort(b);

        // Step 4 : Merge 'a' and 'b' into arr
        merge(a,b,arr);

    }
    public static void merge(int[] a,int[] b,int[] arr){
        int i = 0, j = 0, idx = 0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j])  arr[idx++] = a[i++];
            else  arr[idx++] = b[j++];
        }
        while(i<a.length)    arr[idx++] = a[i++];
        while(j<b.length)     arr[idx++] = b[j++];
    }
    static void print(int[] arr) {
        for(int ele : arr)  {
            System.out.print(ele + " ");
        }
    }
}
