package Arrays;

public class RotateFunctions {
    static void main() {
        int[] nums = {18,4,13,-1,2,7,19,14,11,0,-9,9,4,2,-2,-7,18,18,-7,-5,9,6,-8,3,13,0,15,9,10,-1,17,13,13,-8,3,8,4,19,10,-8,18,15,11,13,11,1,14,2,10,1,11,5,18,5,-8,13,-10,5,-8,-9,-5,9,10,-10,-3,-3,-4,-4,-8,-10};
        print(nums);
        maxRotateFunction(nums);
    }
    public static int maxRotateFunction(int[] nums) {
        int sum = Integer.MIN_VALUE;
        int n = nums.length;
        if(n==1) return 0;
        int j = 1;
        for(int i = 0; i<n; i++){
            if(sum<FunctionValue(nums)) sum = FunctionValue(nums);
            Reverse(nums,0,n-1);
         //print(nums);
            Reverse(nums,0,j-1);
           // print(nums);
            Reverse(nums,j,n-1);
            print(nums);
            j = i+1;
        }
        return sum;
    }
    public static int FunctionValue(int[] nums){
        int s = 0;
        for(int i =0; i<nums.length; i++){
            s += nums[i]*i;
        }
        return s;
    }
    public static int[] Reverse(int[] nums, int i,int j){
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        return nums;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
