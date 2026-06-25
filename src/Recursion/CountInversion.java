package Recursion;

public class CountInversion {
    static int count = 0;
    static void main() {
         int[] nums = {5,2,3,1,6,3};
//         for(int i = 0; i<nums.length-1; i++){
//             for(int j = i+1; j<nums.length; j++){
//                 if(nums[i]>nums[j]){count++;}
//             }
//         }
//        System.out.println(count);
         mergeSort(nums);
        System.out.println(count);
    }
    public static void mergeSort(int[] arr) {
        int n = arr.length;
        if(n==1) return;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        int idx = 0;
        for(int i = 0; i<a.length; i++){
            a[i] = arr[idx++];
        }
        for(int i = 0; i<b.length; i++){
            b[i] = arr[idx++];
        }
        mergeSort(a);
        mergeSort(b);
        int i = 0, j = 0;
        while(i<a.length && j<b.length) {
            if (a[i] > b[j]) {
                count += a.length - i;
                j++;
            }
            else i++;
        }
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
}
