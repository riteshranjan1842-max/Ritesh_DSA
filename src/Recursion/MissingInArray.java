package Recursion;


import static Arrays.RotateArray.print;

public class MissingInArray {
    static void main() {
        int[] arr = {9,-4,0,1,7,3,3};
        //print(arr);
//        System.out.println(missingNum(arr));
        System.out.println(firstMissingPositive(arr));

    }
    public static int firstMissingPositive(int[] arr) {
        int n = arr.length;
        int i = 0;
        while(i<arr.length){

            if(arr[i]==i+1  || arr[i]<=0 || arr[i]>n)  i++;
            else{
                int idx =  arr[i]-1;
                swap(arr,i,idx);
                if(arr[i]==arr[idx]) i++;
            }
        }
         for(i = 0; i<arr.length; i++){
             if(arr[i]!=i+1) return i+1;
         }
         return i+1;
    }


    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static int missingNum(int[] arr) {
        int n = 1 + arr.length;
        int i = 0;
        while(i<arr.length){
            if(arr[i]==i+1  || arr[i]==n)  i++;
            else{
                int idx =  arr[i]-1;
                swap(arr,i,idx);
            }
        }
        for(int j=0;j<arr.length;j++){
            if(arr[j]!= i+1) return i+1;
        }
        return n;
    }
}
