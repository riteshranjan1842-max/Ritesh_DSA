package Recursion;


public class RecursionOnArrays {
    static void main(String[] args) {
         int[] arr = {1,2,3,4,5,6,7,8};
//         resPrint(arr,0);

        int ele = 7;
        System.out.println(exists(arr,ele,0));
    }
    public static boolean exists(int[] arr, int ele, int idx) {
        if(idx==arr.length) return false;
        if(arr[idx]==ele) return true;
        return exists(arr,ele,idx+1);
    }


    public static void resPrint(int[] arr,int idx){
        if(idx==arr.length) return;
        resPrint(arr,idx+1);
        System.out.print(arr[idx] + " ");

    }
}
