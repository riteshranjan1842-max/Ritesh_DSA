package Basic_Sorting;

public class minSwaps {
    static void main() {
         int nums[] ={18,43,34,16};
        int n = nums.length;
        int s =0;
        for(int i = 0; i<n; i++){
            int sum = 0;
            int m = nums[i];
            while(m>0){
                sum += m%10;
                m /= 10;
            }
            nums[i] = sum;
        }
        print(nums);
        for(int i = 0; i<n; i++){
            if(isSorted(nums)) break;
            int j = i;
            while(j>0 && nums[j]<nums[j-1]){
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1]=temp;
                    s++; j--;
            }
            print(nums);
        }
        System.out.println(s);
    }
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    public static boolean isSorted(int[] arr){
        int s = 0;
        for(int i =0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]) return false;
        }
        return true;
    }
}
//        if(nums[j]>nums[j+1]){
//int temp = nums[j];
//nums[j] = nums[j+1];
//nums[j+1]=temp;
//s++;