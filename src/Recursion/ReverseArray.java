package Recursion;

import static Arrays.RotateArray.print;
//HW
public class ReverseArray {
    static void main() {
        int[] nums = {0,3,2,1,3,2};
        int n = nums.length;
        reverse(nums,0,n-1);
        print(nums);
    }
    public static void reverse(int[] nums, int start, int end) {
        if(start>end) return;
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
        reverse(nums,start+1,end-1);
    }
}
