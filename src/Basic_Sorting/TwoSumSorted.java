package Basic_Sorting;

import java.util.Arrays;

public class TwoSumSorted {
    static void main() {
        int[] arr = {7,0,4,3,2,8,10};
        int target = 9;
        boolean flag = false;
        Arrays.sort(arr); //O(nlogn)
        int i = 0 , j = arr.length-1;
        while(i<j){   //O(n)
            if(arr[i] + arr[j]==target){
                flag = true;
                break;
            }
            else if(arr[i] + arr[j]<target) i++;
            else j--;
        }
        print(arr);
        if(flag) System.out.println("found " + i + " " + j);
        else System.out.println("not found");
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
